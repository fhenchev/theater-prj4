package at.htl.theater.model;

import java.time.LocalDate;

public class Entlehnung {
    private final int inventarnummer;
    private final String theaterstueckName;
    private final int angestelltennummer;
    private final String angestellterName;
    private final LocalDate ausgeliehenAm;

    public Entlehnung(int inventarnummer, String theaterstueckName, int angestelltennummer,
                      String angestellterName, LocalDate ausgeliehenAm) {
        this.inventarnummer = inventarnummer;
        this.theaterstueckName = theaterstueckName;
        this.angestelltennummer = angestelltennummer;
        this.angestellterName = angestellterName;
        this.ausgeliehenAm = ausgeliehenAm;
    }

    public int getInventarnummer() {
        return inventarnummer;
    }

    public String getTheaterstueckName() {
        return theaterstueckName;
    }

    public int getAngestelltennummer() {
        return angestelltennummer;
    }

    public String getAngestellterName() {
        return angestellterName;
    }

    public LocalDate getAusgeliehenAm() {
        return ausgeliehenAm;
    }
}
