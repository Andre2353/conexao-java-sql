package com.adocao.ui;

import com.adocao.dao.AdocaoDAO;
import com.adocao.model.Adocao;
import com.adocao.model.TipoAnimal;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;

/**
 * Interface gráfica (Swing) para cadastro de adoção de animais.
 */
public class CadastroAdocaoFrame extends JFrame {

    private final AdocaoDAO adocaoDAO;

    private final JTextField campoNome = new JTextField(22);
    private final JTextField campoIdade = new JTextField(22);
    private final JComboBox<TipoAnimal> comboTipo = new JComboBox<>(TipoAnimal.values());
    private final JTextField campoRaca = new JTextField(22);
    private final JTextField campoEndereco = new JTextField(22);
    private final JTextField campoTelefone = new JTextField(22);

    public CadastroAdocaoFrame(AdocaoDAO adocaoDAO) {
        this.adocaoDAO = adocaoDAO;
        configurarJanela();
        construirComponentes();
    }

    private void configurarJanela() {
        setTitle("Sistema de Cadastro de Adoção");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));
    }

    private void construirComponentes() {
        JLabel titulo = new JLabel("Cadastro de Adoção de Animais", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(16, 16, 4, 16));
        add(titulo, BorderLayout.NORTH);

        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        adicionarCampo(painelFormulario, gbc, 0, "Nome *:", campoNome);
        adicionarCampo(painelFormulario, gbc, 1, "Idade (anos) *:", campoIdade);
        adicionarCampo(painelFormulario, gbc, 2, "Tipo *:", comboTipo);
        adicionarCampo(painelFormulario, gbc, 3, "Raça:", campoRaca);
        adicionarCampo(painelFormulario, gbc, 4, "Endereço *:", campoEndereco);
        adicionarCampo(painelFormulario, gbc, 5, "Telefone *:", campoTelefone);

        add(painelFormulario, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 16, 8, 16));

        JButton botaoLimpar = new JButton("Limpar");
        botaoLimpar.addActionListener(e -> limparCampos());

        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.addActionListener(e -> salvarAdocao());

        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoSalvar);
        add(painelBotoes, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private void adicionarCampo(JPanel painel, GridBagConstraints gbc, int linha, String rotulo, java.awt.Component campo) {
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.weightx = 0.0;
        painel.add(new JLabel(rotulo), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        painel.add(campo, gbc);
    }

    private void salvarAdocao() {
        String nome = campoNome.getText().trim();
        String idadeTexto = campoIdade.getText().trim();
        TipoAnimal tipo = (TipoAnimal) comboTipo.getSelectedItem();
        String raca = campoRaca.getText().trim();
        String endereco = campoEndereco.getText().trim();
        String telefone = campoTelefone.getText().trim();

        if (nome.isEmpty() || idadeTexto.isEmpty() || tipo == null || endereco.isEmpty() || telefone.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos obrigatórios (*).",
                    "Campos obrigatórios",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int idade;
        try {
            idade = Integer.parseInt(idadeTexto);
            if (idade < 0) {
                throw new NumberFormatException("Idade negativa");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Informe uma idade válida (número inteiro maior ou igual a zero).",
                    "Idade inválida",
                    JOptionPane.WARNING_MESSAGE
            );
            campoIdade.requestFocus();
            return;
        }

        Adocao adocao = new Adocao(
                nome,
                idade,
                tipo,
                raca.isEmpty() ? null : raca,
                endereco,
                telefone
        );

        try {
            adocaoDAO.inserir(adocao);
            JOptionPane.showMessageDialog(
                    this,
                    "Adoção cadastrada com sucesso! (ID: " + adocao.getId() + ")",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );
            limparCampos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar no banco de dados:\n" + ex.getMessage(),
                    "Erro de Persistência",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {
        campoNome.setText("");
        campoIdade.setText("");
        comboTipo.setSelectedIndex(0);
        campoRaca.setText("");
        campoEndereco.setText("");
        campoTelefone.setText("");
        campoNome.requestFocus();
    }
}
