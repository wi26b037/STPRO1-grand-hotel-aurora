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

            if (currentScene.isEnding()) {
                break;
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
        // TODO: falls die Szene einen Hinweis enthält, in state.foundClues markieren und melden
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
        // TODO: Täter, Motiv und Beweis auswählen lassen und passendes Ende bestimmen
    }
}
