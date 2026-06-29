package at.htl.theater.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservierung {
    private final int reservierungsnummer;
    private final String sitzplatz;
    private final int besucherId;
    private final String besucherName;
    private final LocalDate datum;
    private final LocalTime uhrzeit;
    private final String theaterstueckName;

    public Reservierung(int reservierungsnummer, String sitzplatz, int besucherId, String besucherName,
                        LocalDate datum, LocalTime uhrzeit, String theaterstueckName) {
        this.reservierungsnummer = reservierungsnummer;
        this.sitzplatz = sitzplatz;
        this.besucherId = besucherId;
        this.besucherName = besucherName;
        this.datum = datum;
        this.uhrzeit = uhrzeit;
        this.theaterstueckName = theaterstueckName;
    }

    public int getReservierungsnummer() {
        return reservierungsnummer;
    }

    public String getSitzplatz() {
        return sitzplatz;
    }

    public int getBesucherId() {
        return besucherId;
    }

    public String getBesucherName() {
        return besucherName;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public LocalTime getUhrzeit() {
        return uhrzeit;
    }

    public String getTheaterstueckName() {
        return theaterstueckName;
    }
}
