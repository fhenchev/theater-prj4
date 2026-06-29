USE theater_prj4;

-- 1) Muss fehlschlagen: Telefonnummer fuer nicht existierende Person.
INSERT INTO telefonnummer (telefonnummer, svnr_zahl, geburtsdatum)
VALUES ('+43 999 0000', '9999', '1999-09-09');

-- 2) Muss fehlschlagen: derselbe Sitzplatz in derselben Auffuehrung ist schon reserviert.
INSERT INTO reservierung (sitzplatz, besucher_id, datum, uhrzeit)
VALUES ('A1', 101, '2026-07-10', '19:30:00');

-- 3) Muss fehlschlagen: ein Gehaltskonto darf nur einem Angestellten gehoeren.
INSERT INTO angestellter (angestelltennummer, svnr_zahl, geburtsdatum, kontonummer, bankleitzahl)
VALUES (5, '2003', '2001-07-07', 10001, 'BA001');

-- 4) Muss fehlschlagen: Aversion darf nicht gegen sich selbst und nicht unsortiert eingetragen werden.
INSERT INTO aversion (kuenstler1_nr, kuenstler2_nr)
VALUES (3, 1);

-- 5) Muss fehlschlagen: Auffuehrung darf nur fuer vorhandenes Theaterstueck angelegt werden.
INSERT INTO auffuehrung (datum, uhrzeit, regisseur, budget, theaterstueck_name)
VALUES ('2026-08-01', '20:00:00', 'Test Regie', 1000.00, 'Nicht vorhandenes Stueck');
