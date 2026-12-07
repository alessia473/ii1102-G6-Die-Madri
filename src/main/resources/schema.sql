CREATE TABLE IF NOT EXISTS vols (
    numero_vol          VARCHAR(10)   PRIMARY KEY,
    origine             VARCHAR(50)   NOT NULL,
    destination         VARCHAR(50)   NOT NULL,
    etat                VARCHAR(20)   NOT NULL,
    date_heure_depart   TIMESTAMP     NOT NULL,
    date_heure_arrivee  TIMESTAMP,
    prix                DECIMAL(8,2)  NOT NULL
    );


CREATE TABLE IF NOT EXISTS passagers (
    passeport    VARCHAR(20)   PRIMARY KEY,
    identifiant  VARCHAR(20)   NOT NULL,
    nom          VARCHAR(50)   NOT NULL,
    prenom       VARCHAR(50)   ,
    adresse      VARCHAR(100)  NOT NULL,
    contact      VARCHAR(50)   NOT NULL
    );

CREATE TABLE IF NOT EXISTS reservations (
                                            numero_reservation  INT          PRIMARY KEY,
                                            date_reservation    VARCHAR(20)  NOT NULL,
    statut              VARCHAR(20)  NOT NULL,
    passeport           VARCHAR(20)  NOT NULL,
    numero_vol          VARCHAR(10)  NOT NULL,
    FOREIGN KEY (passeport)  REFERENCES passagers(passeport),
    FOREIGN KEY (numero_vol) REFERENCES vols(numero_vol)
    );

