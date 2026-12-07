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

            if (currentScene.isEnding()) {
                break;
            }

            if (state.currentScene == Story.SCENE_ACCUSE) {
                accuse(input, suspects, clues, state);
                continue;
            }


            printChoices(currentScene.choices(), state);
            int selectedChoiceNumber = readNumber(input, 1, currentScene.choices().length);
            Choice choice = currentScene.choices()[selectedChoiceNumber - 1];

            state.currentScene = choice.nextScene();
        }

        // TODO: Spielschleife
        //  1. aktuelle Szene anzeigen (printScene)
        //  2. gefundenen Hinweis merken (collectClue)
        //  3. Ende? -> Schleife verlassen
        //  4. verfügbare Wahlmöglichkeiten anzeigen und Eingabe lesen
        //  5. Zeit abziehen, state.currentScene = choice.nextScene()
        //  6. Zeit abgelaufen? -> Ende "Zeit abgelaufen"

        input.close();
    }

    static void printIntro() {
        // TODO: Titel, Einleitung und Spielanleitung ausgeben
        System.out.println("Tod im Grandhotel Aurora");
        System.out.println("Ein Detektivspiel für die Konsole");
        System.out.println("Autor: Markus");
        System.out.println("Lehrveranstaltung: Strukturierte Programmierung 1");
        System.out.println();
        System.out.println("Du hast " + Story.MAX_ACTIONS + " Aktionen, um den Fall zu lösen.");
        System.out.println("Viel Glück!");
        System.out.println();
        System.out.println("----------------------------------------------------");
        System.out.println();
    }

    static void printScene(Scene scene, GameState state) {
        System.out.println(scene.title());
        System.out.println(scene.text());
        System.out.println("Verbleibende Aktionen: " + state.actionsLeft);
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
        // TODO: prüfen, ob der benötigte Hinweis (requiredClue) gefunden wurde
        return true;
    }

    static void printChoices(Choice[] choices, GameState state) {
        for (int i = 0; i < choices.length; i++) {
            Choice choice = choices[i];
            if (isChoiceAvailable(choice, state)) {
                System.out.println((i + 1) + ") " + choice.text());
            }
        }
    }

    static int readNumber(Scanner input, int min, int max) {
        System.out.print("\nDeine Auswahl: ");
        int number = input.nextInt();
        System.out.println();

        if( number < min || number > max) {
            System.out.println("Ungültige Eingabe! Bitte eine Zahl zwischen " + min + " und " + max + " eingeben.");
            return readNumber(input, min, max);
        }

        return number;
    }

    static void printInventory(Clue[] clues, GameState state) {
        // TODO: alle gefundenen Hinweise auflisten
    }

    static void accuse(Scanner input, Suspect[] suspects, Clue[] clues, GameState state) {
        int culprit = askCulprit(input, suspects);
        int motive = askMotive(input, suspects);
        int evidence = askEvidence(input, clues, state);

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
