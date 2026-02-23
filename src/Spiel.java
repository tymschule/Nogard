import java.util.Scanner;

/**
 *  Dies ist die Hauptklasse der Anwendung "Die Welt von Nogard".
 *  
 *  "Die Welt von Nogard" ist ein sehr einfaches, textbasiertes Adventure-Game, in dem sich ein Spieler durch Nogard bewegen kann. 
 *  
 *  Das Spiel sollte auf jeden Fall ausgebaut werden, damit es interessanter wird!
 * 
 *  Zum Spielen muss an einer Instanz dieser Klasse die Methode "spielen()" aufgerufen werden.
 * 
 *  Diese Klasse erzeugt und initialisiert alle Objekte der Anwendung: 
 *  - Sie legt alle Bereiche an. Anschließend startet das Spiel.
 *  - Sie wertet die Befehle aus und sorgt für ihre Ausführung.
 */
public class Spiel {

	private Bereich aktiverBereich;

    public Spiel() {
        // Erzeugt das Dorf beim Anlegen des Spiel-Objekts
        erzeugeDorf();
    }

    /**
     * Die Hauptmethode zum Spielen. 
     * Läuft bis zum Ende des Spiels in einer Schleife.
     */
    public void spielen() {
        // Die Bereiche erzeugen.


        ausgebenStartText();

        // Befehle einlesen und auswerten.
        Scanner scannerZeile = new Scanner(System.in);
        boolean ende;
        do {
            // Eingabeaufforderung anzeigen.
            System.out.print("> ");
            // Befehlszeile lesen.
            String input = scannerZeile.nextLine();
            // Befehl interpretieren.
            String[] befehl = input.trim().split(" ");
            // Abbruch bei fehlender Eingabe.
            if(befehl.length == 0) {
                ausgebenFehlerBefehl();
                ende = false;
            }
            else {
	            // Auswerten des Befehls.
	            String befehlWort = befehl[0].trim();
	            if (befehlWort.equalsIgnoreCase("go")) {
	            	if (befehl.length < 2) {
	                    System.out.println("Wohin möchtest Du gehen?");
	            	}
	            	else {
	            		String richtung = befehl[1].trim();
	            		Bereich neuerBereich;
	        	        if(richtung.equalsIgnoreCase("north")) {
	        	            neuerBereich = aktiverBereich.getNord();
	        	        }
	        	        else if(richtung.equalsIgnoreCase("east")) {
	        	            neuerBereich = aktiverBereich.getOst();
	        	        }
	        	        else if(richtung.equalsIgnoreCase("south")) {
	        	            neuerBereich = aktiverBereich.getSued();
	        	        }
	        	        else if(richtung.equalsIgnoreCase("west")) {
	        	            neuerBereich = aktiverBereich.getWest();
	        	        }
	        	        else {
	        	        	neuerBereich = null;
	        	        }
	        	        // Auswertung der gefundenen Bereichs.
	        	        if (neuerBereich == null) {
	        	            System.out.println("Dort geht es nicht weiter.");
	        	        }
	        	        else {
	        	            aktiverBereich = neuerBereich;
                            ausgebenBereichsInfo();
                        }
	            	}
	        	    ende = false;
	            }
	            else if (befehlWort.equalsIgnoreCase("help")) {
                    ausgebenHilfeText();
                    ende = false;
	            }
	            else if (befehlWort.equalsIgnoreCase("quit")) {
	            	ende = true;
	            }
	            else {
                    ausgebenFehlerBefehl();
                    ende = false;
	            }
            }
        } while (!ende);

        ausgebenEndText();
    }

    private static void ausgebenHilfeText() {
        System.out.println("Du irrst in Nogard herum.");
        System.out.println("Dir stehen folgende Befehle zur Verfügung:");
        System.out.println("\tgo");
        System.out.println("\tquit");
        System.out.println("\thelp");
    }

    private static void ausgebenEndText() {
        // Endbildschirm ausgeben.
        System.out.println("Danke für dieses Spiel. Auf Wiedersehen.");
    }

    private void ausgebenStartText() {
        // Begrüßungsbildschirm ausgeben.
        System.out.println("Willkommen in Nogard!");
        System.out.println("Entdecke die Welt von Nogard. Doch Vorsicht, überall lauern Gefahren!");
        System.out.println("Wenn du Hilfe benötigst, tippe 'help'.");
        System.out.println();
        ausgebenBereichsInfo();
    }

    private void erzeugeDorf() {
        Bereich friedhof = new Bereich("auf einem Friedhof, umgeben von dunklen Tannen");
        Bereich wald = new Bereich("im dunklen Stadtwald von Nogard");
        Bereich taverne = new Bereich("in der Taverne, mit zwielichtigen Gestalten an der Theke");
        Bereich hexenhaus = new Bereich("im finsteren Hexenhaus");
        Bereich rathaus = new Bereich("im Rathaus von Nogard");

        // Die Nachbarschaften festlegen.
        friedhof.setNachbarn(null, hexenhaus, null, null);
        wald.setNachbarn(null, taverne, hexenhaus, null);
        taverne.setNachbarn(rathaus, null, null, wald);
        hexenhaus.setNachbarn(null, rathaus, wald, friedhof);
        rathaus.setNachbarn(null, null, taverne, hexenhaus);

        // Das Spielt startet im Wald.
        aktiverBereich = wald;
    }

    private static void ausgebenFehlerBefehl() {
        System.out.println("Ich weiß nicht, was Du meinst ...");
    }

    private void ausgebenBereichsInfo() {
        System.out.println("Du befindest dich " + aktiverBereich.getBeschreibung() + ".");
        System.out.println("Du kannst gehen nach:");
        if(aktiverBereich.getNord() != null) {
            System.out.println("\tNorden.");
        }
        if(aktiverBereich.getOst() != null) {
            System.out.println("\tOsten.");
        }
        if(aktiverBereich.getSued() != null) {
            System.out.println("\tSüden.");
        }
        if(aktiverBereich.getWest() != null) {
            System.out.println("\tWesten.");
        }
    }

}
