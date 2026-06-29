package at.htl.theater.model;

public class Rollenbuch {
    private final int inventarnummer;
    private final String isbn;
    private final String theaterstueckName;
    private final String autor;

    public Rollenbuch(int inventarnummer, String isbn, String theaterstueckName, String autor) {
        this.inventarnummer = inventarnummer;
        this.isbn = isbn;
        this.theaterstueckName = theaterstueckName;
        this.autor = autor;
    }

    public int getInventarnummer() {
        return inventarnummer;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTheaterstueckName() {
        return theaterstueckName;
    }

    public String getAutor() {
        return autor;
    }

    public String getAnzeigeName() {
        return inventarnummer + " - " + theaterstueckName + " / " + autor;
    }
}
