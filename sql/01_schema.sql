-- PRJ4 Theater: relationales Schema fuer MySQL
-- Ausfuehren als MySQL-Admin/root.

DROP DATABASE IF EXISTS theater_prj4;

CREATE DATABASE theater_prj4
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'theater_user'@'localhost' IDENTIFIED BY 'theater_pw';
GRANT ALL PRIVILEGES ON theater_prj4.* TO 'theater_user'@'localhost';
FLUSH PRIVILEGES;

USE theater_prj4;

CREATE TABLE ort (
    plz INT PRIMARY KEY,
    ort VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE person (
    svnr_zahl CHAR(4) NOT NULL,
    geburtsdatum DATE NOT NULL,
    vorname VARCHAR(255) NOT NULL,
    nachname VARCHAR(255) NOT NULL,
    strasse VARCHAR(255) NOT NULL,
    hausnummer VARCHAR(20) NOT NULL,
    plz INT NOT NULL,

    PRIMARY KEY (svnr_zahl, geburtsdatum),

    CONSTRAINT fk_person_ort
        FOREIGN KEY (plz)
        REFERENCES ort(plz),

    CONSTRAINT chk_person_svnr_zahl
        CHECK (svnr_zahl REGEXP '^[0-9]{4}$')
) ENGINE=InnoDB;

CREATE TABLE telefonnummer (
    svnr_zahl CHAR(4) NOT NULL,
    geburtsdatum DATE NOT NULL,
    telefonnummer VARCHAR(50) NOT NULL,

    PRIMARY KEY (svnr_zahl, geburtsdatum, telefonnummer),

    CONSTRAINT fk_telefonnummer_person
        FOREIGN KEY (svnr_zahl, geburtsdatum)
        REFERENCES person(svnr_zahl, geburtsdatum)
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE bank (
    bankleitzahl VARCHAR(20) PRIMARY KEY,
    bankname VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE gehaltskonto (
    kontonummer INT NOT NULL,
    bankleitzahl VARCHAR(20) NOT NULL,
    kontostand DECIMAL(12,2) NOT NULL,

    PRIMARY KEY (kontonummer, bankleitzahl),

    CONSTRAINT fk_gehaltskonto_bank
        FOREIGN KEY (bankleitzahl)
        REFERENCES bank(bankleitzahl)
) ENGINE=InnoDB;

CREATE TABLE angestellter (
    angestelltennummer INT PRIMARY KEY,
    svnr_zahl CHAR(4) NOT NULL,
    geburtsdatum DATE NOT NULL,
    kontonummer INT NOT NULL,
    bankleitzahl VARCHAR(20) NOT NULL,

    UNIQUE (svnr_zahl, geburtsdatum),
    UNIQUE (kontonummer, bankleitzahl),

    CONSTRAINT fk_angestellter_person
        FOREIGN KEY (svnr_zahl, geburtsdatum)
        REFERENCES person(svnr_zahl, geburtsdatum),

    CONSTRAINT fk_angestellter_gehaltskonto
        FOREIGN KEY (kontonummer, bankleitzahl)
        REFERENCES gehaltskonto(kontonummer, bankleitzahl)
) ENGINE=InnoDB;

CREATE TABLE kuenstler (
    angestelltennummer INT PRIMARY KEY,
    kuenstlername VARCHAR(255) NOT NULL UNIQUE,
    einstellungsdatum DATE NOT NULL,

    CONSTRAINT fk_kuenstler_angestellter
        FOREIGN KEY (angestelltennummer)
        REFERENCES angestellter(angestelltennummer)
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE buehnenarbeiter (
    angestelltennummer INT PRIMARY KEY,

    CONSTRAINT fk_buehnenarbeiter_angestellter
        FOREIGN KEY (angestelltennummer)
        REFERENCES angestellter(angestelltennummer)
        ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE besucher (
    kundennummer INT PRIMARY KEY,
    svnr_zahl CHAR(4) NOT NULL,
    geburtsdatum DATE NOT NULL,
    lieblingskuenstler_nr INT NOT NULL,

    UNIQUE (svnr_zahl, geburtsdatum),

    CONSTRAINT fk_besucher_person
        FOREIGN KEY (svnr_zahl, geburtsdatum)
        REFERENCES person(svnr_zahl, geburtsdatum),

    CONSTRAINT fk_besucher_lieblingskuenstler
        FOREIGN KEY (lieblingskuenstler_nr)
        REFERENCES kuenstler(angestelltennummer)
) ENGINE=InnoDB;

CREATE TABLE aversion (
    kuenstler1_nr INT NOT NULL,
    kuenstler2_nr INT NOT NULL,

    PRIMARY KEY (kuenstler1_nr, kuenstler2_nr),

    CONSTRAINT fk_aversion_kuenstler1
        FOREIGN KEY (kuenstler1_nr)
        REFERENCES kuenstler(angestelltennummer),

    CONSTRAINT fk_aversion_kuenstler2
        FOREIGN KEY (kuenstler2_nr)
        REFERENCES kuenstler(angestelltennummer),

    CONSTRAINT chk_aversion_sortiert
        CHECK (kuenstler1_nr < kuenstler2_nr)
) ENGINE=InnoDB;

CREATE TABLE theaterstueck (
    name VARCHAR(255) PRIMARY KEY,
    notwendige_buehnenarbeiter INT NOT NULL,
    probendauer_erfahrungswert INT NOT NULL,

    CONSTRAINT chk_theaterstueck_arbeiter
        CHECK (notwendige_buehnenarbeiter >= 0),

    CONSTRAINT chk_theaterstueck_proben
        CHECK (probendauer_erfahrungswert >= 0)
) ENGINE=InnoDB;

CREATE TABLE sprache (
    bezeichnung VARCHAR(255) PRIMARY KEY
) ENGINE=InnoDB;

CREATE TABLE kann_spielen (
    kuenstler_nr INT NOT NULL,
    sprache VARCHAR(255) NOT NULL,
    stueck VARCHAR(255) NOT NULL,

    PRIMARY KEY (kuenstler_nr, sprache, stueck),

    CONSTRAINT fk_kann_spielen_kuenstler
        FOREIGN KEY (kuenstler_nr)
        REFERENCES kuenstler(angestelltennummer),

    CONSTRAINT fk_kann_spielen_sprache
        FOREIGN KEY (sprache)
        REFERENCES sprache(bezeichnung),

    CONSTRAINT fk_kann_spielen_stueck
        FOREIGN KEY (stueck)
        REFERENCES theaterstueck(name)
) ENGINE=InnoDB;

CREATE TABLE auffuehrung (
    datum DATE NOT NULL,
    uhrzeit TIME NOT NULL,
    regisseur VARCHAR(255) NOT NULL,
    budget DECIMAL(12,2) NOT NULL,
    theaterstueck_name VARCHAR(255) NOT NULL,

    PRIMARY KEY (datum, uhrzeit),

    CONSTRAINT fk_auffuehrung_theaterstueck
        FOREIGN KEY (theaterstueck_name)
        REFERENCES theaterstueck(name),

    CONSTRAINT chk_auffuehrung_budget
        CHECK (budget >= 0)
) ENGINE=InnoDB;

CREATE TABLE spielt_in (
    kuenstler_nr INT NOT NULL,
    auffuehrung_datum DATE NOT NULL,
    auffuehrung_uhrzeit TIME NOT NULL,

    PRIMARY KEY (kuenstler_nr, auffuehrung_datum, auffuehrung_uhrzeit),

    CONSTRAINT fk_spielt_in_kuenstler
        FOREIGN KEY (kuenstler_nr)
        REFERENCES kuenstler(angestelltennummer),

    CONSTRAINT fk_spielt_in_auffuehrung
        FOREIGN KEY (auffuehrung_datum, auffuehrung_uhrzeit)
        REFERENCES auffuehrung(datum, uhrzeit)
) ENGINE=InnoDB;

CREATE TABLE reservierung (
    reservierungsnummer INT PRIMARY KEY AUTO_INCREMENT,
    sitzplatz VARCHAR(20) NOT NULL,
    besucher_id INT NOT NULL,
    datum DATE NOT NULL,
    uhrzeit TIME NOT NULL,

    UNIQUE (datum, uhrzeit, sitzplatz),

    CONSTRAINT fk_reservierung_besucher
        FOREIGN KEY (besucher_id)
        REFERENCES besucher(kundennummer),

    CONSTRAINT fk_reservierung_auffuehrung
        FOREIGN KEY (datum, uhrzeit)
        REFERENCES auffuehrung(datum, uhrzeit)
) ENGINE=InnoDB;

CREATE TABLE rollenbuchtyp (
    isbn VARCHAR(20) PRIMARY KEY,
    autor VARCHAR(255) NOT NULL,
    theaterstueck_name VARCHAR(255) NOT NULL UNIQUE,

    CONSTRAINT fk_rollenbuchtyp_theaterstueck
        FOREIGN KEY (theaterstueck_name)
        REFERENCES theaterstueck(name)
) ENGINE=InnoDB;

CREATE TABLE rollenbuch (
    inventarnummer INT PRIMARY KEY,
    isbn VARCHAR(20) NOT NULL,

    CONSTRAINT fk_rollenbuch_typ
        FOREIGN KEY (isbn)
        REFERENCES rollenbuchtyp(isbn)
) ENGINE=InnoDB;

CREATE TABLE entleiht (
    inventarnummer INT PRIMARY KEY,
    angestelltennummer INT NOT NULL,
    ausgeliehen_am DATE NOT NULL,

    CONSTRAINT fk_entleiht_rollenbuch
        FOREIGN KEY (inventarnummer)
        REFERENCES rollenbuch(inventarnummer),

    CONSTRAINT fk_entleiht_angestellter
        FOREIGN KEY (angestelltennummer)
        REFERENCES angestellter(angestelltennummer)
) ENGINE=InnoDB;

DELIMITER //

CREATE TRIGGER trg_entleiht_pruefe_insert
BEFORE INSERT ON entleiht
FOR EACH ROW
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM kuenstler
        WHERE angestelltennummer = NEW.angestelltennummer
    )
    AND NOT EXISTS (
        SELECT 1
        FROM buehnenarbeiter
        WHERE angestelltennummer = NEW.angestelltennummer
    ) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Nur Kuenstler oder Buehnenarbeiter duerfen Rollenbuecher entleihen.';
    END IF;
END//

CREATE TRIGGER trg_entleiht_pruefe_update
BEFORE UPDATE ON entleiht
FOR EACH ROW
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM kuenstler
        WHERE angestelltennummer = NEW.angestelltennummer
    )
    AND NOT EXISTS (
        SELECT 1
        FROM buehnenarbeiter
        WHERE angestelltennummer = NEW.angestelltennummer
    ) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Nur Kuenstler oder Buehnenarbeiter duerfen Rollenbuecher entleihen.';
    END IF;
END//

DELIMITER ;
