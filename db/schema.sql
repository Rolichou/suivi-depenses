CREATE DATABASE IF NOT EXISTS suivi_depenses CHARACTER SET utf8mb4;
USE suivi_depenses;

CREATE TABLE IF NOT EXISTS depenses (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    libelle      VARCHAR(100)  NOT NULL,
    categorie    VARCHAR(50)   NOT NULL,
    montant      DECIMAL(10,2) NOT NULL CHECK (montant > 0),
    date_depense DATE          NOT NULL
);
