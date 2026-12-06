/**
 * Alle Inhalte des Spiels: Szenen, Hinweise und Verdächtige.
 * Story-Inhalte gehören hierher, nicht als if-Ketten in Main.
 */
class Story {

    static final int MAX_ACTIONS = 12;
    static final int NO_CLUE = -1;

    // Indizes der Hinweise im Array von clues()
    static final int CLUE_LETTER = 0;      // halb verbrannter Brief im Kamin
    static final int CLUE_VIAL = 1;        // leeres Medizinfläschchen
    static final int CLUE_NOTEBOOK = 2;    // Lenas Notizbuch mit Schuldnerliste
    static final int CLUE_ARTICLE = 3;     // Zeitungsartikel über gefälschte Rezepte
    static final int CLUE_BUTLER = 4;      // Aussage des Butlers
    static final int CLUE_COGNAC = 5;      // Cognac, den nur Viktor trank
    static final int CLUE_WILL = 6;        // falsche Fährte: Testament-Gespräch
    static final int CLUE_DISMISSAL = 7;   // falsche Fährte: Emils Kündigungsbrief
    static final int CLUE_PHOTO = 8;       // falsche Fährte: Lenas Foto vom Tatort

    // Indizes der Verdächtigen im Array von suspects()
    static final int SUSPECT_CLARA = 0;
    static final int SUSPECT_DOCTOR = 1;
    static final int SUSPECT_EMIL = 2;
    static final int SUSPECT_LENA = 3;

    // Indizes der Szenen im Array von scenes()
    static final int SCENE_START = 0;
    static final int SCENE_LIBRARY = 1;
    static final int SCENE_LIBRARY_FIREPLACE = 2;
    static final int SCENE_LIBRARY_COGNAC = 3;
    static final int SCENE_SALON = 4;
    static final int SCENE_CLARA_TALK = 5;
    static final int SCENE_KITCHEN = 6;
    static final int SCENE_KITCHEN_TRASH = 7;
    static final int SCENE_DOCTOR_ROOM = 8;
    static final int SCENE_DOCTOR_TALK = 9;
    static final int SCENE_DOCTOR_CONFRONT = 10;
    static final int SCENE_STAFF_ROOMS = 11;
    static final int SCENE_EMIL_TALK = 12;
    static final int SCENE_EMIL_DISMISSAL = 13;
    static final int SCENE_LENA_ROOM = 14;
    static final int SCENE_LENA_TALK = 15;
    static final int SCENE_LENA_NOTEBOOK = 16;
    static final int SCENE_LENA_ARTICLE = 17;
    static final int SCENE_LENA_TRUST = 18;
    static final int SCENE_ACCUSE = 19;
    static final int SCENE_END_PERFECT = 20;
    static final int SCENE_END_PARTIAL = 21;
    static final int SCENE_END_WRONG_CLARA = 22;
    static final int SCENE_END_WRONG_EMIL = 23;
    static final int SCENE_END_WRONG_LENA = 24;
    static final int SCENE_END_TIME_UP = 25;
    static final int SCENE_END_SECRET = 26;
    static final int SCENE_COUNT = 27;

    static Scene[] scenes() {
        Scene[] scenes = new Scene[SCENE_COUNT];

        // Eingangshalle: von hier aus erreicht man alle Räume
        scenes[SCENE_START] = new Scene(
                "Eingangshalle",
                "Draußen heult der Schneesturm, die Drehtür des Grandhotels Aurora ist zugefroren. "
                        + "In der Eingangshalle flackern die Gaslampen über Marmorboden und Samtsesseln. "
                        + "Der Portier hat dir die Lage erklärt: Viktor Brandt liegt tot in der Bibliothek, "
                        + "vergiftet. Bis zum Morgengrauen kommt niemand herein oder hinaus. "
                        + "Von hier führen Türen zur Bibliothek, zum Salon und zur Küche. Über die Treppe "
                        + "erreichst du das Arztzimmer, die Personalräume und das Zimmer der Journalistin.",
                new Choice[] {
                        new Choice("Die Bibliothek betreten", SCENE_LIBRARY, NO_CLUE, 1),
                        new Choice("In den Salon gehen", SCENE_SALON, NO_CLUE, 1),
                        new Choice("In die Küche gehen", SCENE_KITCHEN, NO_CLUE, 1),
                        new Choice("Zum Arztzimmer gehen", SCENE_DOCTOR_ROOM, NO_CLUE, 1),
                        new Choice("Die Personalräume aufsuchen", SCENE_STAFF_ROOMS, NO_CLUE, 1),
                        new Choice("An Lenas Zimmertür klopfen", SCENE_LENA_ROOM, NO_CLUE, 1),
                        new Choice("Alle versammeln und Anklage erheben", SCENE_ACCUSE, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        // Bibliothek
        scenes[SCENE_LIBRARY] = new Scene(
                "Bibliothek",
                "Bis zur Decke reichen die Bücherregale. Viktor Brandt sitzt zusammengesunken in "
                        + "seinem Lehnstuhl, die Hand noch neben einem Cognacglas. Im Kamin glimmt die Glut, "
                        + "dazwischen liegt etwas Papier, das nicht ganz verbrannt ist. Die Tür war von innen "
                        + "verschlossen, als man ihn fand.",
                new Choice[] {
                        new Choice("Den Kamin untersuchen", SCENE_LIBRARY_FIREPLACE, NO_CLUE, 1),
                        new Choice("Das Cognacglas untersuchen", SCENE_LIBRARY_COGNAC, NO_CLUE, 1),
                        new Choice("Zurück zur Eingangshalle", SCENE_START, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_LIBRARY_FIREPLACE] = new Scene(
                "Der Kamin",
                "Mit dem Schürhaken ziehst du ein angekohltes Blatt aus der Glut. Es ist Viktors "
                        + "Handschrift: „Felix, Sie schulden mir 20.000 Schilling. Zahlen Sie bis Monatsende, "
                        + "oder ich bringe Ihre gefälschten Rezepte zur Polizei.“ Der Rest ist verbrannt.",
                new Choice[] {
                        new Choice("Zurück", SCENE_LIBRARY, NO_CLUE, 0)
                },
                CLUE_LETTER,
                false);

        scenes[SCENE_LIBRARY_COGNAC] = new Scene(
                "Das Cognacglas",
                "Am Glasrand haftet ein bitterer Geruch, der nicht zum Cognac passt. Die Flasche "
                        + "daneben trägt ein Etikett mit Viktors Initialen. Das ganze Personal weiß, dass niemand "
                        + "außer ihm davon trinken durfte. Das Gift war also nur für Viktor bestimmt.",
                new Choice[] {
                        new Choice("Zurück", SCENE_LIBRARY, NO_CLUE, 0)
                },
                CLUE_COGNAC,
                false);

        // Salon
        scenes[SCENE_SALON] = new Scene(
                "Salon",
                "Im Salon brennt ein Feuer. Clara Brandt sitzt in Trauerschwarz am Fenster und starrt "
                        + "in den Schnee hinaus. Auf dem Spieltisch liegen noch die Karten vom Abend.",
                new Choice[] {
                        new Choice("Clara Brandt befragen", SCENE_CLARA_TALK, NO_CLUE, 1),
                        new Choice("Zurück zur Eingangshalle", SCENE_START, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_CLARA_TALK] = new Scene(
                "Gespräch mit Clara Brandt",
                "„Ja, wir haben gestritten“, sagt Clara leise. „Über das Testament. Viktor wollte sein "
                        + "Vermögen einer Stiftung vermachen. Aber ich war den ganzen Abend hier beim Kartenspiel, "
                        + "fragen Sie die Gäste.“ Ihre Hände zittern, doch ihr Blick bleibt fest.",
                new Choice[] {
                        new Choice("Zurück", SCENE_SALON, NO_CLUE, 0)
                },
                CLUE_WILL,
                false);

        // Küche
        scenes[SCENE_KITCHEN] = new Scene(
                "Küche",
                "Kupfertöpfe hängen über dem Herd, der Geruch von Zwiebeln liegt noch in der Luft. "
                        + "Die Köchin ist längst schlafen gegangen. Neben der Hintertür steht ein Abfalleimer.",
                new Choice[] {
                        new Choice("Den Abfalleimer durchsuchen", SCENE_KITCHEN_TRASH, NO_CLUE, 1),
                        new Choice("Zurück zur Eingangshalle", SCENE_START, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_KITCHEN_TRASH] = new Scene(
                "Der Abfalleimer",
                "Unter Kartoffelschalen findest du ein kleines, leeres Glasfläschchen. Auf dem "
                        + "Etikett steht: „Digitalis. Praxis Dr. F. Hartmann, Wien“. Jemand wollte es loswerden.",
                new Choice[] {
                        new Choice("Zurück", SCENE_KITCHEN, NO_CLUE, 0)
                },
                CLUE_VIAL,
                false);

        // Arztzimmer
        scenes[SCENE_DOCTOR_ROOM] = new Scene(
                "Arztzimmer",
                "Dr. Felix Hartmann empfängt dich im Morgenmantel. Seine Arzttasche steht offen auf dem "
                        + "Tisch, daneben eine halb leere Flasche Wein. Er wirkt nervös.",
                new Choice[] {
                        new Choice("Dr. Hartmann befragen", SCENE_DOCTOR_TALK, NO_CLUE, 1),
                        new Choice("Dr. Hartmann mit dem Brief konfrontieren", SCENE_DOCTOR_CONFRONT, CLUE_LETTER, 1),
                        new Choice("Zurück zur Eingangshalle", SCENE_START, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_DOCTOR_TALK] = new Scene(
                "Gespräch mit Dr. Hartmann",
                "„Viktor war ein alter Freund“, sagt Hartmann. „Ich habe mich gegen neun Uhr "
                        + "hingelegt und bis zum Lärm geschlafen. Schreckliche Sache. Ein Herzleiden "
                        + "vielleicht?“ Er weicht deinem Blick aus.",
                new Choice[] {
                        new Choice("Zurück", SCENE_DOCTOR_ROOM, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_DOCTOR_CONFRONT] = new Scene(
                "Hartmann in die Enge getrieben",
                "Du legst den angekohlten Brief auf den Tisch. Hartmann wird bleich. „Das … das "
                        + "beweist gar nichts. Ja, ich schulde ihm Geld. Und ja, er hat mir gedroht. Aber "
                        + "deshalb bringt man doch niemanden um!“ Seine Stimme bricht.",
                new Choice[] {
                        new Choice("Zurück", SCENE_DOCTOR_ROOM, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        // Personalräume
        scenes[SCENE_STAFF_ROOMS] = new Scene(
                "Personalräume",
                "Ein schmaler Gang mit einfachen Kammern. Emil, der Butler, packt im Licht einer "
                        + "Kerze einen Koffer. Auf seinem Schreibtisch liegt ein geöffneter Brief.",
                new Choice[] {
                        new Choice("Emil befragen", SCENE_EMIL_TALK, NO_CLUE, 1),
                        new Choice("Emils Schreibtisch untersuchen", SCENE_EMIL_DISMISSAL, NO_CLUE, 1),
                        new Choice("Zurück zur Eingangshalle", SCENE_START, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_EMIL_TALK] = new Scene(
                "Gespräch mit Emil",
                "„Ich habe den Schlüssel zur Bibliothek, das stimmt“, sagt Emil. „Aber gegen zehn Uhr "
                        + "habe ich Dr. Hartmann aus der Bibliothek kommen sehen. Er hatte es sehr eilig und ist "
                        + "Richtung Küche gegangen.“",
                new Choice[] {
                        new Choice("Zurück", SCENE_STAFF_ROOMS, NO_CLUE, 0)
                },
                CLUE_BUTLER,
                false);

        scenes[SCENE_EMIL_DISMISSAL] = new Scene(
                "Der Brief auf dem Schreibtisch",
                "Es ist Emils Kündigung, unterschrieben von Viktor Brandt: „Wegen wiederholter "
                        + "Unpünktlichkeit fristlos entlassen.“ Nach dreißig Jahren im Dienst. Ein Motiv, "
                        + "gewiss, aber beweist es auch etwas?",
                new Choice[] {
                        new Choice("Zurück", SCENE_STAFF_ROOMS, NO_CLUE, 0)
                },
                CLUE_DISMISSAL,
                false);

        // Lenas Zimmer
        scenes[SCENE_LENA_ROOM] = new Scene(
                "Lenas Zimmer",
                "Lena Vogt öffnet erst nach dem dritten Klopfen. Auf dem Schreibtisch stapeln sich "
                        + "Papiere, daneben liegen ein Notizbuch und ein Zeitungsausschnitt. Eine Kamera hängt "
                        + "über der Stuhllehne.",
                new Choice[] {
                        new Choice("Lena Vogt befragen", SCENE_LENA_TALK, NO_CLUE, 1),
                        new Choice("Das Notizbuch lesen", SCENE_LENA_NOTEBOOK, NO_CLUE, 1),
                        new Choice("Den Zeitungsausschnitt lesen", SCENE_LENA_ARTICLE, NO_CLUE, 1),
                        new Choice("Lena ins Vertrauen ziehen", SCENE_LENA_TRUST, CLUE_NOTEBOOK, 1),
                        new Choice("Zurück zur Eingangshalle", SCENE_START, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        scenes[SCENE_LENA_TALK] = new Scene(
                "Gespräch mit Lena Vogt",
                "Lena zeigt dir widerwillig ein Foto. Es zeigt die Bibliothek, aufgenommen um neun "
                        + "Uhr abends. „Ich habe mich hineingeschlichen, um Unterlagen zu fotografieren. "
                        + "Viktor lebte da noch, er hat mich hinausgeworfen.“",
                new Choice[] {
                        new Choice("Zurück", SCENE_LENA_ROOM, NO_CLUE, 0)
                },
                CLUE_PHOTO,
                false);

        scenes[SCENE_LENA_NOTEBOOK] = new Scene(
                "Lenas Notizbuch",
                "Eine Liste mit Namen und Beträgen: alle Menschen, die Viktor Brandt Geld schulden. "
                        + "Ganz oben, dick unterstrichen: „Dr. F. Hartmann, 20.000 S., erpresst?“",
                new Choice[] {
                        new Choice("Zurück", SCENE_LENA_ROOM, NO_CLUE, 0)
                },
                CLUE_NOTEBOOK,
                false);

        scenes[SCENE_LENA_ARTICLE] = new Scene(
                "Der Zeitungsausschnitt",
                "Ein Artikelentwurf von Lena: „Wiener Arzt fälscht Rezepte für Morphium und Digitalis.“ "
                        + "Der Name des Arztes ist geschwärzt, nur die Initialen „Dr. H.“ sind zu lesen.",
                new Choice[] {
                        new Choice("Zurück", SCENE_LENA_ROOM, NO_CLUE, 0)
                },
                CLUE_ARTICLE,
                false);

        scenes[SCENE_LENA_TRUST] = new Scene(
                "Ein Bündnis",
                "Du zeigst Lena, dass du ihr Notizbuch kennst. Sie seufzt und nickt. „Gut. Wenn Sie "
                        + "den Mörder finden, gebe ich Ihnen alles, was ich über Viktors Geschäfte weiß. "
                        + "Zusammen bringen wir die ganze Wahrheit ans Licht.“",
                new Choice[] {
                        new Choice("Zurück", SCENE_LENA_ROOM, NO_CLUE, 0)
                },
                NO_CLUE,
                false);

        // Anklage: Main ruft hier accuse() auf, deshalb keine Wahlmöglichkeiten
        scenes[SCENE_ACCUSE] = new Scene(
                "Die Anklage",
                "Du versammelst alle Verdächtigen in der Eingangshalle. Clara, Dr. Hartmann, Emil "
                        + "und Lena sehen dich angespannt an. Draußen wird der Himmel langsam heller. "
                        + "Jetzt musst du sagen, wer Viktor Brandt getötet hat, warum, und womit du es beweist.",
                new Choice[0],
                NO_CLUE,
                false);

        // Enden
        scenes[SCENE_END_PERFECT] = new Scene(
                "Ende: Der Fall ist gelöst",
                "Du legst den Brief und das Fläschchen nebeneinander. Hartmann sinkt in einen Sessel. "
                        + "„Er hätte mich ruiniert“, flüstert er. Als die Polizei am Morgen durch den Schnee "
                        + "kommt, wartet der Arzt bereits in Handschellen. Gerechtigkeit für Viktor Brandt.",
                new Choice[0],
                NO_CLUE,
                true);

        scenes[SCENE_END_PARTIAL] = new Scene(
                "Ende: Ein halber Erfolg",
                "Du beschuldigst Dr. Hartmann, und du hast recht. Doch deine Beweise reichen nicht. "
                        + "Sein Anwalt zerpflückt die Anklage vor Gericht, und Hartmann verlässt den Saal als "
                        + "freier Mann. Er lächelt dir im Vorbeigehen zu.",
                new Choice[0],
                NO_CLUE,
                true);

        scenes[SCENE_END_WRONG_CLARA] = new Scene(
                "Ende: Justizirrtum",
                "Clara Brandt wird verhaftet. Die Zeitungen nennen sie „die Witwe von Aurora“. Erst "
                        + "Jahre später gesteht ein alter Arzt auf dem Sterbebett die Tat. Für Clara kommt "
                        + "die Wahrheit zu spät.",
                new Choice[0],
                NO_CLUE,
                true);

        scenes[SCENE_END_WRONG_EMIL] = new Scene(
                "Ende: Justizirrtum",
                "Emil wird abgeführt, ohne ein Wort zu sagen. Ein entlassener Butler mit dem "
                        + "Schlüssel, für das Gericht ist der Fall klar. Dr. Hartmann reist am nächsten "
                        + "Tag ab und wird nie wieder gesehen.",
                new Choice[0],
                NO_CLUE,
                true);

        scenes[SCENE_END_WRONG_LENA] = new Scene(
                "Ende: Justizirrtum",
                "Lena Vogt wird verhaftet, ihre Kamera beschlagnahmt. Ihr Artikel über Viktors "
                        + "Geschäfte erscheint nie. Die Männer auf ihrer Schuldnerliste atmen auf, allen "
                        + "voran Dr. Hartmann.",
                new Choice[0],
                NO_CLUE,
                true);

        scenes[SCENE_END_TIME_UP] = new Scene(
                "Ende: Die Zeit ist abgelaufen",
                "Das erste Morgenlicht fällt durch die Fenster, der Sturm hat sich gelegt. Die Polizei "
                        + "übernimmt den Fall, doch die Spuren sind verwischt. Mit dem ersten Zug verlässt "
                        + "Dr. Hartmann die Stadt. Der Tod im Grandhotel Aurora bleibt ungesühnt.",
                new Choice[0],
                NO_CLUE,
                true);

        scenes[SCENE_END_SECRET] = new Scene(
                "Geheimes Ende: Die ganze Wahrheit",
                "Hartmann gesteht. Doch das ist erst der Anfang: Mit Lenas Unterlagen deckst du Viktors "
                        + "ganzes Netz aus Erpressung und Bestechung auf. Eine Woche später titelt die Zeitung: "
                        + "„Skandal im Grandhotel Aurora!“ Unter dem Artikel stehen zwei Namen: Lenas und deiner.",
                new Choice[0],
                NO_CLUE,
                true);

        return scenes;
    }

    static Clue[] clues() {
        Clue[] clues = new Clue[9];
        clues[CLUE_LETTER] = new Clue(
                "Halb verbrannter Brief",
                "Viktor fordert von Dr. Hartmann 20.000 Schilling und droht, seine gefälschten "
                        + "Rezepte der Polizei zu melden.",
                false);
        clues[CLUE_VIAL] = new Clue(
                "Leeres Medizinfläschchen",
                "Digitalis aus der Praxis von Dr. F. Hartmann, versteckt im Küchenabfall.",
                false);
        clues[CLUE_NOTEBOOK] = new Clue(
                "Lenas Notizbuch",
                "Liste von Viktors Schuldnern. Ganz oben steht Dr. Hartmann mit 20.000 Schilling.",
                false);
        clues[CLUE_ARTICLE] = new Clue(
                "Zeitungsausschnitt",
                "Lenas Artikelentwurf über einen Wiener Arzt „Dr. H.“, der Rezepte fälscht.",
                false);
        clues[CLUE_BUTLER] = new Clue(
                "Aussage des Butlers",
                "Emil sah Dr. Hartmann gegen zehn Uhr eilig aus der Bibliothek kommen.",
                false);
        clues[CLUE_COGNAC] = new Clue(
                "Viktors Cognac",
                "Das Gift war im Cognac, von dem nur Viktor trinken durfte.",
                false);
        clues[CLUE_WILL] = new Clue(
                "Streit um das Testament",
                "Clara stritt mit Viktor über das Testament, war aber den ganzen Abend beim Kartenspiel.",
                true);
        clues[CLUE_DISMISSAL] = new Clue(
                "Emils Kündigung",
                "Viktor hat Emil nach dreißig Jahren fristlos entlassen.",
                true);
        clues[CLUE_PHOTO] = new Clue(
                "Lenas Foto",
                "Ein Foto der Bibliothek um neun Uhr. Viktor lebte da noch.",
                true);
        return clues;
    }

    static Suspect[] suspects() {
        Suspect[] suspects = new Suspect[4];
        suspects[SUSPECT_CLARA] = new Suspect(
                "Clara Brandt",
                "Ehefrau",
                "Erbt das gesamte Vermögen, falls das Testament nicht geändert wird",
                "War den ganzen Abend mit Gästen beim Kartenspiel im Salon",
                false);
        suspects[SUSPECT_DOCTOR] = new Suspect(
                "Dr. Felix Hartmann",
                "Hausarzt",
                "Hohe Schulden bei Viktor, der drohte, seine gefälschten Rezepte aufzudecken",
                "Behauptet, ab neun Uhr geschlafen zu haben",
                true);
        suspects[SUSPECT_EMIL] = new Suspect(
                "Emil",
                "Butler",
                "Wurde gestern nach dreißig Jahren fristlos entlassen",
                "Packte in den Personalräumen seinen Koffer",
                false);
        suspects[SUSPECT_LENA] = new Suspect(
                "Lena Vogt",
                "Journalistin",
                "Viktor wollte ihren Artikel über seine Geschäfte verhindern",
                "Arbeitete in ihrem Zimmer an ihrem Artikel",
                false);
        return suspects;
    }
}
