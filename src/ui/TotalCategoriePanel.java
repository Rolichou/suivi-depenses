package com.groupe14.depenses.ui;

import java.awt.*;
import java.math.BigDecimal;
import java.util.Map;
import javax.swing.*;

public class TotalCategoriePanel extends JPanel {
    public TotalCategoriePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createTitledBorder("Totaux par catégorie"));
        setPreferredSize(new Dimension(230, 0));
    }

    public void afficher(Map<String, BigDecimal> totaux) {
        removeAll();
        BigDecimal total = BigDecimal.ZERO;
        for (var e : totaux.entrySet()) {
            add(new JLabel(e.getKey() + " : " + e.getValue()));
            total = total.add(e.getValue());
        }
        add(Box.createVerticalStrut(10));
        add(new JLabel("Total : " + total));
        revalidate();
        repaint();
    }
}
