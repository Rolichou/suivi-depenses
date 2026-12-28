package com.groupe14.depenses.service;

import com.groupe14.depenses.dao.DepenseDAO;
import com.groupe14.depenses.model.Depense;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

public class DepenseService {
    private final DepenseDAO dao;

    public DepenseService(DepenseDAO dao) { this.dao = dao; }

    public List<Depense> lister() throws SQLException { return dao.findAll(); }
    public Map<String, BigDecimal> totaux() throws SQLException { return dao.sumByCategorie(); }
    public void supprimer(int id) throws SQLException { dao.delete(id); }

    /** id = 0 pour une nouvelle dépense. */
    public void enregistrer(int id, String libelle, String categorie, String montant, String date)
            throws SQLException {
        Depense d = valider(id, libelle, categorie, montant, date);
        if (id == 0) dao.insert(d); else dao.update(d);
    }

    private Depense valider(int id, String libelle, String categorie, String montant, String date) {
        if (libelle.isBlank() || categorie.isBlank() || montant.isBlank() || date.isBlank())
            throw new IllegalArgumentException("Tous les champs sont obligatoires.");
        if (libelle.trim().length() > 100 || categorie.trim().length() > 50)
            throw new IllegalArgumentException("Libellé (100 max) ou catégorie (50 max) trop long.");
        BigDecimal m;
        try {
            m = new BigDecimal(montant.trim().replace(',', '.')).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException | ArithmeticException e) {
            throw new IllegalArgumentException("Montant invalide.");
        }
        if (m.signum() <= 0 || m.compareTo(new BigDecimal("99999999.99")) > 0)
            throw new IllegalArgumentException("Le montant doit être supérieur à 0 (et raisonnable).");
        try {
            return new Depense(id, libelle.trim(), categorie.trim(), m, LocalDate.parse(date.trim()));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date attendue au format AAAA-MM-JJ.");
        }
    }
}
