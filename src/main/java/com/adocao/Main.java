package com.adocao;

import com.adocao.dao.AdocaoDAO;
import com.adocao.ui.CadastroAdocaoFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Ponto de entrada da aplicação de Cadastro de Adoção de Animais.
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Mantém o Look and Feel padrão caso o tema nativo não esteja disponível
        }

        SwingUtilities.invokeLater(() -> {
            AdocaoDAO adocaoDAO = new AdocaoDAO();
            CadastroAdocaoFrame tela = new CadastroAdocaoFrame(adocaoDAO);
            tela.setVisible(true);
        });
    }
}
