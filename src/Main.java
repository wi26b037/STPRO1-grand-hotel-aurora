import java.util.Scanner;

/**
 * Tod im Grandhotel Aurora - ein Detektivspiel für die Konsole.
 * Autor: Markus
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Scene[] scenes = Story.scenes();
        Clue[] clues = Story.clues();
        Suspect[] suspects = Story.suspects();
        GameState state = new GameState(Story.SCENE_START, Story.MAX_ACTIONS, clues.length);

        printIntro();

        while (true) {
            Scene currentScene = scenes[state.currentScene];
            printScene(currentScene, state);
            collectClue(currentScene, clues, state);

            if (state.currentScene == Story.SCENE_LENA_TRUST) {
                state.trustsLena = true;
            }

            if (currentScene.isEnding()) {
                break;
            }

            if (state.currentScene == Story.SCENE_ACCUSE) {
                accuse(input, suspects, clues, state);
                continue;
            }

            if (state.actionsLeft <= 0) {
                state.currentScene = Story.SCENE_END_TIME_UP;
                continue;
            }

            printChoices(currentScene.choices(), state);
            Choice choice = readChoice(input, currentScene.choices(), state, clues);

            state.currentScene = choice.nextScene();
            state.actionsLeft -= choice.timeCost();
        }

        input.close();
    }

    static void printIntro() {
        System.out.println("Tod im Grandhotel Aurora");
        System.out.println("Ein Detektivspiel für die Konsole");
        System.out.println("Autor: Markus Ager");
        System.out.println();
        System.out.println("Du hast " + Story.MAX_ACTIONS + " Aktionen, um den Fall zu lösen.");
        System.out.println();
        System.out.println("Spielanleitung:");
        System.out.println("- Wähle eine Aktion, indem du ihre Nummer eingibst.");
        System.out.println("- Untersuche Räume und befrage Verdächtige, um Hinweise zu sammeln.");
        System.out.println("- Manche Möglichkeiten erscheinen erst, wenn du den passenden Hinweis gefunden hast.");
        System.out.println("- Jede Aktion kostet Zeit. Zurückgehen ist kostenlos.");
        System.out.println("- Mit 0 siehst du jederzeit deine gesammelten Hinweise.");
        System.out.println("- Erhebe in der Eingangshalle Anklage: Nenne Täter, Motiv und Beweis.");
        System.out.println("- Ist die Zeit abgelaufen, bevor du Anklage erhebst, entkommt der Täter.");
        System.out.println();
        System.out.println("Viel Glück!");
        System.out.println();
        System.out.println("----------------------------------------------------");
        System.out.println();
    }

    static void printScene(Scene scene, GameState state) {
        System.out.println(scene.title());
        System.out.println(scene.text());

        if (!scene.isEnding()) {
            System.out.println();
            System.out.println("Verbleibende Aktionen: " + state.actionsLeft);
        }

        System.out.println();
    }

    static void collectClue(Scene scene, Clue[] clues, GameState state) {
        int clue = scene.foundClue();

        if (clue == Story.NO_CLUE || state.foundClues[clue]) {
            return;
        }

        state.foundClues[clue] = true;
        System.out.println("Neuer Hinweis gefunden: " + clues[clue].name());
        System.out.println();
    }

    static boolean isChoiceAvailable(Choice choice, GameState state) {
        if (choice.requiredClue() == Story.NO_CLUE) {
            return true;
        } else {
            return state.foundClues[choice.requiredClue()];
        }
    }

    static void printChoices(Choice[] choices, GameState state) {
        for (int i = 0; i < choices.length; i++) {
            Choice choice = choices[i];
            
            if (isChoiceAvailable(choice, state)) {
                System.out.println((i + 1) + ") " + choice.text());
            }
        }

        System.out.println("0) " + "Inventar anzeigen");
    }

    static int readNumber(Scanner input, int min, int max) {
        while (true) {
            System.out.print("\nDeine Auswahl: ");
            
            if (!input.hasNextInt()) {
                System.out.println("Ungültige Eingabe! Gib eine Zahl ein.");
                input.nextLine();
                continue;
            }
            
            int number = input.nextInt();
            input.nextLine();
            
            if (number < min || number > max) {
                System.out.println("Ungültige Eingabe! Gib eine Zahl zwischen " + min + " und " + max + " ein.");
                continue;
            }
            
            System.out.println();
            return number;
        }
    }

    static Choice readChoice(Scanner input, Choice[] choices, GameState state, Clue[] clues) {
        int number = readNumber(input, 0, choices.length);

        if (number == 0) {
            printInventory(clues, state);
            return readChoice(input, choices, state, clues);
        }

        if (!isChoiceAvailable(choices[number - 1], state)) {
            System.out.println("Ungültige Eingabe! Diese Wahl ist nicht verfügbar.");
            return readChoice(input, choices, state, clues);
        }

        return choices[number - 1];
    }

    static void printInventory(Clue[] clues, GameState state) {
        boolean anyFound = false;

        for (int i = 0; i < clues.length; i++) {
            if (state.foundClues[i]) {
                System.out.println("- " + clues[i].name());
                System.out.println("  " + clues[i].description());
                anyFound = true;
            }
        }

        if (!anyFound) {
            System.out.println("Du hast noch keine Hinweise gefunden.");
        }
    }

    static void accuse(Scanner input, Suspect[] suspects, Clue[] clues, GameState state) {
        int culprit = askCulprit(input, suspects);
        int motive = askMotive(input, suspects);
        int evidence = askEvidence(input, clues, state);

        if (state.foundClues[evidence] && clues[evidence].isRedHerring()) {
            System.out.println("Dieser Hinweis war eine falsche Fährte.");
            System.out.println();
        }

        if (!suspects[culprit].isMurderer()) {
            state.currentScene = wrongAccusationEnding(culprit);
        } else if (suspects[motive].isMurderer() && isConvincingEvidence(evidence, state)) {
            if (state.trustsLena) {
                state.currentScene = Story.SCENE_END_SECRET;
            } else {
                state.currentScene = Story.SCENE_END_PERFECT;
            }
        } else {
            state.currentScene = Story.SCENE_END_PARTIAL;
        }
    }

    static int askCulprit(Scanner input, Suspect[] suspects) {
        System.out.println("Wer ist der Täter?");

        for (int i = 0; i < suspects.length; i++) {
            System.out.println((i + 1) + ") " + suspects[i].name() + " (" + suspects[i].role() + ")");
            System.out.println("   " + suspects[i].alibi());
        }

        return readNumber(input, 1, suspects.length) - 1;
    }

    static int askMotive(Scanner input, Suspect[] suspects) {
        System.out.println("Was ist das Motiv?");

        for (int i = 0; i < suspects.length; i++) {
            System.out.println((i + 1) + ") " + suspects[i].motive());
        }

        return readNumber(input, 1, suspects.length) - 1;
    }

    static int askEvidence(Scanner input, Clue[] clues, GameState state) {
        System.out.println("Was ist dein Beweis?");
        boolean anyFound = false;

        for (int i = 0; i < clues.length; i++) {
            if (state.foundClues[i]) {
                System.out.println((i + 1) + ") " + clues[i].name());
                anyFound = true;
            }
        }

        if (!anyFound) {
            System.out.println("Du hast keine Hinweise gefunden. Wähle trotzdem eine Zahl.");
        }

        return readNumber(input, 1, clues.length) - 1;
    }

    static boolean isConvincingEvidence(int clue, GameState state) {
        boolean isProof = clue == Story.CLUE_LETTER || clue == Story.CLUE_VIAL;
        return isProof && state.foundClues[clue];
    }

    static int wrongAccusationEnding(int suspect) {
        switch (suspect) {
            case Story.SUSPECT_CLARA:
                return Story.SCENE_END_WRONG_CLARA;
            case Story.SUSPECT_EMIL:
                return Story.SCENE_END_WRONG_EMIL;
            default:
                return Story.SCENE_END_WRONG_LENA;
        }
    }
}
