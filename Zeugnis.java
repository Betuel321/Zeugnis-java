import java.util.ArrayList;
import java.util.Collections;

public class Zeugnis {

    // Personendaten
    private String vorname;
    private String nachname;

    // Datum
    private String geburtsdatum;   // Format: TT.MM.JJJJ
    private String zeugnisdatum;   // Format: TT.MM.JJJJ

    // Gegenstände (max. 10)
    private ArrayList<Gegenstand> gegenstaende;
    private static final int MAX_GEGENSTAENDE = 10;

    // Konstruktor
    public Zeugnis(String vorname, String nachname, String geburtsdatum, String zeugnisdatum) {
        this.vorname       = vorname;
        this.nachname      = nachname;
        this.geburtsdatum  = geburtsdatum;
        this.zeugnisdatum  = zeugnisdatum;
        this.gegenstaende  = new ArrayList<>();
    }

    // Gegenstand hinzufügen (max. 10)
    public void addSubject(Gegenstand g) {
        if (gegenstaende.size() >= MAX_GEGENSTAENDE) {
            System.out.println("Maximale Anzahl von " + MAX_GEGENSTAENDE + " Gegenständen erreicht!");
            return;
        }
        gegenstaende.add(g);
        System.out.println("\"" + g.getBezeichnung() + "\" hinzugefügt.");
    }

    // Gegenstände alphabetisch sortieren (Bubble Sort mit Collections.swap)
    public void sortSubjects() {
        int n = gegenstaende.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (gegenstaende.get(j).getBezeichnung()
                        .compareToIgnoreCase(gegenstaende.get(j + 1).getBezeichnung()) > 0) {
                    Collections.swap(gegenstaende, j, j + 1);
                }
            }
        }
        System.out.println("Gegenstände wurden alphabetisch sortiert.");
    }

    // Zeugnis ausgeben
    public void printCertificate() {
        System.out.println("============================================");
        System.out.println("              S C H U L Z E U G N I S      ");
        System.out.println("============================================");
        System.out.println("Name:            " + vorname + " " + nachname);
        System.out.println("Geburtsdatum:    " + geburtsdatum);
        System.out.println("Zeugnisdatum:    " + zeugnisdatum);
        System.out.println("--------------------------------------------");
        System.out.printf("%-5s %-25s %s%n", "Kurz", "Gegenstand", "Note");
        System.out.println("--------------------------------------------");

        for (Gegenstand g : gegenstaende) {
            System.out.printf("%-5s %-25s %d%n",
                    g.getKurzbezeichnung(),
                    g.getBezeichnung(),
                    g.getNote());
        }

        System.out.println("============================================");
        System.out.println("Anzahl Gegenstände: " + gegenstaende.size());
        System.out.println("============================================");
    }
}
