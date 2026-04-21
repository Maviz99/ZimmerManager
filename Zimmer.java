public class Zimmer {
    boolean geschirrGewaschen = false ;
    boolean kleidungGewaschen = false;
    boolean kleidungImSchrank = false;
    boolean bettGemacht = false;
    boolean gesaugt = false;
    boolean eingekauft = false;
    
    public void wascheGeschirr(){geschirrGewaschen = true;}
    public void macheBett(){bettGemacht=true;}
    public void wascheKleidung(){kleidungGewaschen=true;}
    public void imSchrankKleidung(){kleidungImSchrank=true;}
    public void sauge(){gesaugt=true;}
    public void geheEinkauf(EinkaufListe liste)
    { 
      // 1. Wir prüfen, ob überhaupt etwas auf der Liste steht
        if (liste.istLeer()) {
        System.out.println("Die Liste ist schon leer. Ich muss nicht losgehen.");
        eingekauft = true; // Ziel erreicht
        return; // Methode hier abbrechen, weil nichts zu tun ist
       }

     System.out.println("Ich gehe jetzt einkaufen...");

        // 2. Wir arbeiten die Liste ab, bis sie leer ist
        // Wir nehmen immer das erste Element (Index 0) und kaufen es
         while (!liste.istLeer()) {
        // Wir holen uns den Namen des ersten Artikels zum Anzeigen
        String artikel = liste.artikelListe.get(0); 
        
        // Wir nutzen die Methode der Einkaufsliste zum Löschen
        liste.artikelKaufen(artikel);
        }

        // 3. Dein Plan: Wenn die Liste leer ist, wird eingekauft auf true gesetzt
         if (liste.istLeer()) {
        this.eingekauft = true;
        System.out.println("Alle Artikel erledigt. Status: eingekauft = true.");
         }

    }

    // 2. Die Methode für den Sauberkeits-Check
    public void checkSauberkeit() {
        if (geschirrGewaschen && kleidungGewaschen && kleidungImSchrank && bettGemacht && gesaugt && eingekauft) {
            System.out.println("Das Zimmer ist perfekt sauber! Künstlerin am Werk.");
        } else {
            System.out.println("Noch zu tun:");
            if (!geschirrGewaschen) System.out.println("- Geschirr spülen");
            if (!bettGemacht) System.out.println("- Bett machen");
            if (!eingekauft) System.out.println("- Einkaufen gehen");
            // ... hier kannst du die anderen ergänzen
        }
    }


}
