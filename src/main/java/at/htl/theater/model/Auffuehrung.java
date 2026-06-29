package at.htl.theater.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Auffuehrung {
    private final LocalDate datum;
    private final LocalTime uhrzeit;
    private final String theaterstueckName;
    private final String regisseur;
    private final BigDecimal budget;
    private final int notwendigeBuehnenarbeiter;
    private final String kuenstler;

    public Auffuehrung(LocalDate datum, LocalTime uhrzeit, String theaterstueckName,
                       String regisseur, BigDecimal budget, int notwendigeBuehnenarbeiter,
                       String kuenstler) {
        this.datum = datum;
        this.uhrzeit = uhrzeit;
        this.theaterstueckName = theaterstueckName;
        this.regisseur = regisseur;
        this.budget = budget;
        this.notwendigeBuehnenarbeiter = notwendigeBuehnenarbeiter;
        this.kuenstler = kuenstler;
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

    public String getRegisseur() {
        return regisseur;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public int getNotwendigeBuehnenarbeiter() {
        return notwendigeBuehnenarbeiter;
    }

    public String getKuenstler() {
        return kuenstler;
    }

    public String getKey() {
        return datum + "|" + uhrzeit;
    }
}
