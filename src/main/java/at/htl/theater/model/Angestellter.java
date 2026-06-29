package at.htl.theater.model;

public class Angestellter {
    private final int angestelltennummer;
    private final String name;
    private final String typ;

    public Angestellter(int angestelltennummer, String name, String typ) {
        this.angestelltennummer = angestelltennummer;
        this.name = name;
        this.typ = typ;
    }

    public int getAngestelltennummer() {
        return angestelltennummer;
    }

    public String getName() {
        return name;
    }

    public String getTyp() {
        return typ;
    }

    public String getAnzeigeName() {
        return angestelltennummer + " - " + name + " (" + typ + ")";
    }
}
