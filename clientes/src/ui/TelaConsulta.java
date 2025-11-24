package ui;

import dao.ClienteDAO;
import java.awt.*;
import javax.swing.*;
import model.Cliente;

public class TelaConsulta extends JFrame {

    public TelaConsulta() {
        setTitle("Consulta de Clientes");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gb = new GridBagConstraints();
        gb.insets = new Insets(5, 5, 5, 5);
        gb.fill = GridBagConstraints.HORIZONTAL;
        gb.weightx = 0;

        JLabel lblPesquisa = new JLabel("Nome ou CPF/CNPJ:");
        JTextField txtPesquisa = new JTextField(20);  // Define um tamanho preferencial

        JButton btnPesquisar = new JButton("Pesquisar");

        JTextArea area = new JTextArea(10, 40);
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);

        JButton btnVoltar = new JButton("Voltar");

        // Linha 0 - Label
        gb.gridx = 0; gb.gridy = 0;
        gb.weightx = 0;
        add(lblPesquisa, gb);

        // Linha 0 - Campo texto (ocupa mais espaço)
        gb.gridx = 1; gb.gridy = 0;
        gb.weightx = 1;
        add(txtPesquisa, gb);

        // Linha 0 - Botão pesquisar
        gb.gridx = 2; gb.gridy = 0;
        gb.weightx = 0;
        add(btnPesquisar, gb);

        // Linha 1 - Área de texto com scroll (ocupa toda a largura)
        gb.gridx = 0; gb.gridy = 1;
        gb.gridwidth = 3;
        gb.weightx = 1;
        gb.weighty = 1;
        gb.fill = GridBagConstraints.BOTH;
        add(scroll, gb);

        // Linha 2 - Botão Voltar (ocupa toda a largura)
        gb.gridx = 0; gb.gridy = 2;
        gb.gridwidth = 3;
        gb.weightx = 0;
        gb.weighty = 0;
        gb.fill = GridBagConstraints.HORIZONTAL;
        add(btnVoltar, gb);

        // Ação do botão Pesquisar
        btnPesquisar.addActionListener(e -> {
            area.setText("");
            String termo = txtPesquisa.getText().trim();
            if (termo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Digite um nome ou CPF/CNPJ para pesquisar.");
                return;
            }
            Cliente c = new ClienteDAO().buscarPorNomeOuCpf(termo);

            if (c != null) {
                area.append("ID: " + c.getId() + "\n");
                area.append("Nome: " + c.getNome() + "\n");
                area.append("CPF/CNPJ: " + c.getCpfCnpj() + "\n");
                area.append("Nascimento: " + c.getDataNascimento() + "\n");
                area.append("Sexo: " + c.getSexo() + "\n");
                area.append("Email: " + c.getEmail() + "\n");
                area.append("Telefone: " + c.getTelefone() + "\n");
            } else {
                JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
            }
        });

        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaInicial();
        });

        setVisible(true);
    }
}
