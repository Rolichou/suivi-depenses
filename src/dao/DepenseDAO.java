package com.groupe14.depenses.dao;

import com.groupe14.depenses.model.Depense;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class DepenseDAO {

    public List<Depense> findAll() throws SQLException {
        String sql = "SELECT id, libelle, categorie, montant, date_depense FROM depenses ORDER BY date_depense DESC, id DESC";
        try (Connection c = DatabaseConnection.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Depense> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Depense(rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getBigDecimal(4), rs.getDate(5).toLocalDate()));
            }
            return list;
        }
    }

    public void insert(Depense d) throws SQLException {
        execute("INSERT INTO depenses (libelle, categorie, montant, date_depense) VALUES (?,?,?,?)",
                d.libelle(), d.categorie(), d.montant(), java.sql.Date.valueOf(d.date()));
    }

    public void update(Depense d) throws SQLException {
        execute("UPDATE depenses SET libelle=?, categorie=?, montant=?, date_depense=? WHERE id=?",
                d.libelle(), d.categorie(), d.montant(), java.sql.Date.valueOf(d.date()), d.id());
    }

    public void delete(int id) throws SQLException {
        execute("DELETE FROM depenses WHERE id=?", id);
    }

    public Map<String, BigDecimal> sumByCategorie() throws SQLException {
        String sql = "SELECT categorie, SUM(montant) FROM depenses GROUP BY categorie ORDER BY categorie";
        try (Connection c = DatabaseConnection.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            Map<String, BigDecimal> totals = new LinkedHashMap<>();
            while (rs.next()) totals.put(rs.getString(1), rs.getBigDecimal(2));
            return totals;
        }
    }

    private void execute(String sql, Object... params) throws SQLException {
        try (Connection c = DatabaseConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            ps.executeUpdate();
        }
    }
}
