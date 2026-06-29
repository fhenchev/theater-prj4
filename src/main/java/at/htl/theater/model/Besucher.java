package at.htl.theater.model;

public class Besucher {
    private final int kundennummer;
    private final String vorname;
    private final String nachname;
    private final String lieblingskuenstler;

    public Besucher(int kundennummer, String vorname, String nachname, String lieblingskuenstler) {
        this.kundennummer = kundennummer;
        this.vorname = vorname;
        this.nachname = nachname;
        this.lieblingskuenstler = lieblingskuenstler;
    }

    public int getKundennummer() {
        return kundennummer;
    }

    public String getVorname() {
        return vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public String getLieblingskuenstler() {
        return lieblingskuenstler;
    }

    public String getAnzeigeName() {
        return kundennummer + " - " + vorname + " " + nachname;
    }
}
