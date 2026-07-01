USE theater_prj4;

INSERT INTO ort (plz, ort) VALUES
(1010, 'Wien'),
(4020, 'Linz'),
(8010, 'Graz'),
(5020, 'Salzburg');

INSERT INTO person
(svnr_zahl, geburtsdatum, vorname, nachname, strasse, hausnummer, plz)
VALUES
('1001', '1980-01-10', 'Anna', 'Auer', 'Buehnengasse', '1', 1010),
('1002', '1975-02-20', 'Bernd', 'Bauer', 'Technikweg', '5', 4020),
('1003', '1990-03-15', 'Clara', 'Canto', 'Opernring', '7', 1010),
('1004', '1985-04-25', 'David', 'Dorn', 'Lichtstrasse', '2', 8010),
('2001', '2000-05-05', 'Eva', 'Ebner', 'Publikumsweg', '9', 5020),
('2002', '1999-06-06', 'Max', 'Moser', 'Theaterplatz', '3', 1010),
('2003', '2001-07-07', 'Nora', 'Novak', 'Saalgasse', '4', 4020);

INSERT INTO telefonnummer
(svnr_zahl, geburtsdatum, telefonnummer)
VALUES
('1001', '1980-01-10', '+43 660 1001'),
('1002', '1975-02-20', '+43 660 1002'),
('1003', '1990-03-15', '+43 660 1003'),
('2001', '2000-05-05', '+43 660 2001'),
('2002', '1999-06-06', '+43 660 2002'),
('2002', '1999-06-06', '+43 660 2002-2');

INSERT INTO bank (bankleitzahl, bankname) VALUES
('BA001', 'Bank Austria'),
('ERSTE', 'Erste Bank');

INSERT INTO gehaltskonto
(kontonummer, bankleitzahl, kontostand)
VALUES
(10001, 'BA001', 1500.00),
(10002, 'BA001', 800.00),
(20001, 'ERSTE', 2300.00),
(20002, 'ERSTE', 1200.00);

INSERT INTO angestellter
(angestelltennummer, svnr_zahl, geburtsdatum, kontonummer, bankleitzahl)
VALUES
(1, '1001', '1980-01-10', 10001, 'BA001'),
(2, '1002', '1975-02-20', 10002, 'BA001'),
(3, '1003', '1990-03-15', 20001, 'ERSTE'),
(4, '1004', '1985-04-25', 20002, 'ERSTE');

INSERT INTO kuenstler
(angestelltennummer, kuenstlername, einstellungsdatum)
VALUES
(1, 'Anna Auer', '2018-09-01'),
(3, 'Clara Canto', '2020-02-15');

INSERT INTO buehnenarbeiter
(angestelltennummer)
VALUES
(2),
(4);

INSERT INTO besucher
(kundennummer, svnr_zahl, geburtsdatum, lieblingskuenstler_nr)
VALUES
(100, '2001', '2000-05-05', 1),
(101, '2002', '1999-06-06', 3),
(102, '2003', '2001-07-07', 1);

INSERT INTO aversion
(kuenstler1_nr, kuenstler2_nr)
VALUES
(1, 3);

INSERT INTO theaterstueck
(name, notwendige_buehnenarbeiter, probendauer_erfahrungswert)
VALUES
('Hamlet', 4, 21),
('Faust', 3, 18),
('Der gute Mensch von Sezuan', 5, 25);

INSERT INTO sprache
(bezeichnung)
VALUES
('Deutsch'),
('Englisch');

INSERT INTO kann_spielen
(kuenstler_nr, sprache, stueck)
VALUES
(1, 'Deutsch', 'Hamlet'),
(1, 'Englisch', 'Hamlet'),
(3, 'Deutsch', 'Faust'),
(3, 'Deutsch', 'Der gute Mensch von Sezuan');

INSERT INTO auffuehrung
(datum, uhrzeit, regisseur, budget, theaterstueck_name)
VALUES
('2026-07-10', '19:30:00', 'Maria Muster', 12000.00, 'Hamlet'),
('2026-07-11', '19:30:00', 'Peter Probe', 9000.00, 'Faust'),
('2026-07-12', '18:00:00', 'Maria Muster', 15000.00, 'Der gute Mensch von Sezuan');

INSERT INTO spielt_in
(kuenstler_nr, auffuehrung_datum, auffuehrung_uhrzeit)
VALUES
(1, '2026-07-10', '19:30:00'),
(3, '2026-07-10', '19:30:00'),
(3, '2026-07-11', '19:30:00'),
(1, '2026-07-12', '18:00:00');

INSERT INTO rollenbuchtyp
(isbn, autor, theaterstueck_name)
VALUES
('978000000001', 'William Shakespeare', 'Hamlet'),
('978000000002', 'Johann Wolfgang Goethe', 'Faust'),
('978000000003', 'Bertolt Brecht', 'Der gute Mensch von Sezuan');

INSERT INTO rollenbuch
(inventarnummer, isbn)
VALUES
(501, '978000000001'),
(502, '978000000001'),
(503, '978000000002'),
(504, '978000000003');

INSERT INTO entleiht
(inventarnummer, angestelltennummer, ausgeliehen_am)
VALUES
(503, 2, CURRENT_DATE);

INSERT INTO reservierung
(sitzplatz, besucher_id, datum, uhrzeit)
VALUES
('A1', 100, '2026-07-10', '19:30:00'),
('B2', 101, '2026-07-11', '19:30:00');
