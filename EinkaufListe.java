import java.util.ArrayList;

public class EinkaufListe {
    // Ein Attribut, das eine Liste von Texten (Strings) speichert
    ArrayList<String> artikelListe = new ArrayList<>();

    // Eine einfache Methode, um Dinge auf den Zettel zu schreiben
    public void artikelHinzufuegen(String name) {
        artikelListe.add(name);
    }

    public void artikelKaufen(String name) {
        artikelListe.remove(name);
    }

    public boolean istLeer() {
        return artikelListe.isEmpty();
    }
}

