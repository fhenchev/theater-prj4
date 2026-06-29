package at.htl.theater.model;
///Die Klasse Person ist mein Model-Objekt. Sie enthält die Daten,
/// die aus mehreren relationalen Tabellen per JOIN abgefragt werden.
/// Dadurch kann ich in der JSP eine übersichtliche Personenliste anzeigen.
///



public class Person {
    private String svnrZahl;
    private String geburtsdatum;
    private String vorname;
    private String nachname;
    private String strasse;
    private String hausnummer;
    private int plz;
    private String ort;

    private String telefonnummern;

    private Integer kundennummer;
    private Integer angestelltennummer;

    private String rollen;
    private String kuenstlername;
    private String einstellungsdatum;
    private String lieblingskuenstler;

    public Person(
            String svnrZahl,
            String geburtsdatum,
            String vorname,
            String nachname,
            String strasse,
            String hausnummer,
            int plz,
            String ort,
            String telefonnummern,
            Integer kundennummer,
            Integer angestelltennummer,
            String rollen,
            String kuenstlername,
            String einstellungsdatum,
            String lieblingskuenstler
    ) {
        this.svnrZahl = svnrZahl;
        this.geburtsdatum = geburtsdatum;
        this.vorname = vorname;
        this.nachname = nachname;
        this.strasse = strasse;
        this.hausnummer = hausnummer;
        this.plz = plz;
        this.ort = ort;
        this.telefonnummern = telefonnummern;
        this.kundennummer = kundennummer;
        this.angestelltennummer = angestelltennummer;
        this.rollen = rollen;
        this.kuenstlername = kuenstlername;
        this.einstellungsdatum = einstellungsdatum;
        this.lieblingskuenstler = lieblingskuenstler;
    }

    public String getSvnrZahl() {
        return svnrZahl;
    }

    public String getGeburtsdatum() {
        return geburtsdatum;
    }

    public String getVorname() {
        return vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public String getStrasse() {
        return strasse;
    }

    public String getHausnummer() {
        return hausnummer;
    }

    public int getPlz() {
        return plz;
    }

    public String getOrt() {
        return ort;
    }

    public String getTelefonnummern() {
        return telefonnummern;
    }

    public Integer getKundennummer() {
        return kundennummer;
    }

    public Integer getAngestelltennummer() {
        return angestelltennummer;
    }

    public String getRollen() {
        return rollen;
    }

    public String getKuenstlername() {
        return kuenstlername;
    }

    public String getEinstellungsdatum() {
        return einstellungsdatum;
    }

    public String getLieblingskuenstler() {
        return lieblingskuenstler;
    }
}