USE theater_prj4;

-- Jede Anweisung einzeln ausfuehren. Jede Anweisung MUSS fehlschlagen.

-- 1) Telefonnummer fuer nicht existierende Person: verletzt Foreign Key.
INSERT INTO telefonnummer (svnr_zahl, geburtsdatum, telefonnummer)
VALUES ('9999', '1999-09-09', '+43 999 0000');

-- 2) Derselbe Sitzplatz in derselben Auffuehrung: verletzt UNIQUE (datum, uhrzeit, sitzplatz).
INSERT INTO reservierung (sitzplatz, besucher_id, datum, uhrzeit)
VALUES ('A1', 101, '2026-07-10', '19:30:00');

-- 3) Gehaltskonto darf nur einem Angestellten gehoeren: verletzt UNIQUE (kontonummer, bankleitzahl).
INSERT INTO angestellter (angestelltennummer, svnr_zahl, geburtsdatum, kontonummer, bankleitzahl)
VALUES (5, '2003', '2001-07-07', 10001, 'BA001');

-- 4) Aversion unsortiert: verletzt CHECK (kuenstler1_nr < kuenstler2_nr).
INSERT INTO aversion (kuenstler1_nr, kuenstler2_nr)
VALUES (3, 1);

-- 5) Auffuehrung fuer nicht existierendes Theaterstueck: verletzt Foreign Key.
INSERT INTO auffuehrung (datum, uhrzeit, regisseur, budget, theaterstueck_name)
VALUES ('2026-08-01', '20:00:00', 'Test Regie', 1000.00, 'Nicht vorhandenes Stueck');

-- 6) Entleihen durch Besucher/nicht berechtigten Angestellten: verletzt Trigger, falls Angestellter existiert aber weder Kuenstler noch Buehnenarbeiter ist.
-- In den Demo-Daten gibt es keinen solchen Angestellten. Deshalb zuerst als eigener Testdatenfall anlegen, wenn gewuenscht.
