package com.groupe14.depenses;

import com.groupe14.depenses.dao.DepenseDAO;
import com.groupe14.depenses.service.DepenseService;
import com.groupe14.depenses.ui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new MainFrame(new DepenseService(new DepenseDAO())).setVisible(true));
    }
}
