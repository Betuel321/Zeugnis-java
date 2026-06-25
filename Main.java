import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // --- Basisdaten einlesen ---
        System.out.println("===== ZEUGNIS ERSTELLEN =====");
        System.out.print("Vorname:       ");
        String vorname = scanner.nextLine();

        System.out.print("Nachname:      ");
        String nachname = scanner.nextLine();

        System.out.print("Geburtsdatum (TT.MM.JJJJ): ");
        String gebDatum = scanner.nextLine();

        System.out.print("Zeugnisdatum (TT.MM.JJJJ): ");
        String zeugnDatum = scanner.nextLine();

        // Zeugnis-Objekt erstellen
        Zeugnis zeugnis = new Zeugnis(vorname, nachname, gebDatum, zeugnDatum);

        // --- Gegenstände einlesen ---
        System.out.println("\nGegenstände eingeben (max. 10, leer lassen zum Beenden):");

        while (true) {
            System.out.print("\nBezeichnung (Enter zum Beenden): ");
            String bezeichnung = scanner.nextLine();
            if (bezeichnung.isEmpty()) break;

            System.out.print("Kurzbezeichnung: ");
            String kurz = scanner.nextLine();

            System.out.print("Note (1-5): ");
            int note = scanner.nextInt();
            scanner.nextLine();

            zeugnis.addSubject(new Gegenstand(bezeichnung, kurz, note));
        }

        // --- Sortieren ---
        zeugnis.sortSubjects();

        // --- Zeugnis ausgeben ---
        System.out.println();
        zeugnis.printCertificate();

        scanner.close();
    }
}
