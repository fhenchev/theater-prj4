package at.htl.theater.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class ReservierungDraft implements Serializable {
    private LocalDate datum;
    private LocalTime uhrzeit;
    private String theaterstueckName;
    private Integer besucherId;
    private String besucherName;
    private String sitzplatz;

    public ReservierungDraft(LocalDate datum, LocalTime uhrzeit, String theaterstueckName) {
        this.datum = datum;
        this.uhrzeit = uhrzeit;
        this.theaterstueckName = theaterstueckName;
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

    public Integer getBesucherId() {
        return besucherId;
    }

    public void setBesucherId(Integer besucherId) {
        this.besucherId = besucherId;
    }

    public String getBesucherName() {
        return besucherName;
    }

    public void setBesucherName(String besucherName) {
        this.besucherName = besucherName;
    }

    public String getSitzplatz() {
        return sitzplatz;
    }

    public void setSitzplatz(String sitzplatz) {
        this.sitzplatz = sitzplatz;
    }
}
