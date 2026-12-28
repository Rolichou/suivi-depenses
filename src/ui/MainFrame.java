package com.groupe14.depenses.ui;

import com.groupe14.depenses.model.Depense;
import com.groupe14.depenses.service.DepenseService;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private final DepenseService service;
    private List<Depense> depenses = new ArrayList<>();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[] {"Libellé", "Catégorie", "Montant", "Date"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final TotalCategoriePanel totaux = new TotalCategoriePanel();
    private final JTextField libelle = new JTextField(12);
    private final JComboBox<String> categorie = new JComboBox<>(
            new String[] {"Alimentation", "Transport", "Logement", "Loisirs", "Autre"});
    private final JTextField montant = new JTextField(7);
    private final JTextField date = new JTextField(LocalDate.now().toString(), 9);

    public MainFrame(DepenseService service) {
        super("Suivi des dépenses");
        this.service = service;
        categorie.setEditable(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> remplirChamps());

        JPanel form = new JPanel();
        form.add(new JLabel("Libellé")); form.add(libelle);
        form.add(new JLabel("Catégorie")); form.add(categorie);
        form.add(new JLabel("Montant")); form.add(montant);
        form.add(new JLabel("Date")); form.add(date);

        JPanel boutons = new JPanel();
        bouton(boutons, "Ajouter", () -> enregistrer(0));
        bouton(boutons, "Modifier", () -> {
            Depense d = selection();
            if (d != null) enregistrer(d.id());
        });
        bouton(boutons, "Supprimer", this::supprimer);

        JPanel bas = new JPanel(new GridLayout(2, 1));
        bas.add(form);
        bas.add(boutons);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(totaux, BorderLayout.EAST);
        add(bas, BorderLayout.SOUTH);
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        executer(this::rafraichir);
    }

    private interface Action { void run() throws SQLException; }

    private void bouton(JPanel p, String texte, Action a) {
        JButton b = new JButton(texte);
        b.addActionListener(e -> executer(a));
        p.add(b);
    }

    private void executer(Action a) {
        try {
            a.run();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Depense selection() {
        int r = table.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Sélectionnez une dépense.");
            return null;
        }
        return depenses.get(r);
    }

    private void remplirChamps() {
        int r = table.getSelectedRow();
        if (r < 0 || r >= depenses.size()) return;
        Depense d = depenses.get(r);
        libelle.setText(d.libelle());
        categorie.setSelectedItem(d.categorie());
        montant.setText(d.montant().toPlainString());
        date.setText(d.date().toString());
    }

    private void enregistrer(int id) throws SQLException {
        service.enregistrer(id, libelle.getText(), String.valueOf(categorie.getEditor().getItem()),
                montant.getText(), date.getText());
        rafraichir();
    }

    private void supprimer() throws SQLException {
        Depense d = selection();
        if (d == null) return;
        int ok = JOptionPane.showConfirmDialog(this, "Supprimer « " + d.libelle() + " » ?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            service.supprimer(d.id());
            rafraichir();
        }
    }

    private void rafraichir() throws SQLException {
        depenses = service.lister();
        model.setRowCount(0);
        for (Depense d : depenses)
            model.addRow(new Object[] {d.libelle(), d.categorie(), d.montant(), d.date()});
        totaux.afficher(service.totaux());
    }
}
