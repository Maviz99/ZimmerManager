public class Main {
    public static void main(String[] args) {
        // Hier bringst du alles zusammen
        EinkaufListe liste = new EinkaufListe();
        liste.artikelHinzufuegen("Brot");

        Zimmer meinZimmer = new Zimmer();
        meinZimmer.geheEinkauf(liste);
        
        meinZimmer.checkSauberkeit();
    }
}
