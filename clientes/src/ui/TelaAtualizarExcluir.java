package ui;

import dao.ClienteDAO;
import java.awt.*;
import javax.swing.*;
import model.Cliente;

public class TelaAtualizarExcluir extends JFrame {

    public TelaAtualizarExcluir() {
        setTitle("Atualizar / Excluir Cliente");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gb = new GridBagConstraints();
        gb.insets = new Insets(5, 5, 5, 5);
        gb.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblPesquisa = new JLabel("Nome ou CPF/CNPJ:");
        JTextField txtPesquisa = new JTextField();
        JButton btnBuscar = new JButton("Buscar");

        JLabel lblId = new JLabel("ID:");
        JTextField txtId = new JTextField();
        txtId.setEditable(false);

        JLabel lblNome = new JLabel("Nome:");
        JTextField txtNome = new JTextField();

        JLabel lblCpf = new JLabel("CPF/CNPJ:");
        JTextField txtCpf = new JTextField();

        JLabel lblData = new JLabel("Nascimento:");
        JTextField txtData = new JTextField();

        JLabel lblEmail = new JLabel("Email:");
        JTextField txtEmail = new JTextField();

        JLabel lblTel = new JLabel("Telefone:");
        JTextField txtTel = new JTextField();

        JLabel lblSexo = new JLabel("Sexo:");
        JRadioButton masc = new JRadioButton("Masculino");
        JRadioButton fem = new JRadioButton("Feminino");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(masc);
        grupo.add(fem);

        JButton btAtt = new JButton("Atualizar");
        JButton btDel = new JButton("Excluir");
        JButton btVoltar = new JButton("Voltar");

        int y = 0;
        gb.gridx = 0; gb.gridy = y; add(lblPesquisa, gb);
        gb.gridx = 1; gb.gridy = y; add(txtPesquisa, gb);
        gb.gridx = 2; gb.gridy = y++; add(btnBuscar, gb);

        gb.gridx = 0; gb.gridy = y; add(lblId, gb);
        gb.gridx = 1; gb.gridy = y++; add(txtId, gb);

        gb.gridx = 0; gb.gridy = y; add(lblNome, gb);
        gb.gridx = 1; gb.gridy = y++; add(txtNome, gb);

        gb.gridx = 0; gb.gridy = y; add(lblCpf, gb);
        gb.gridx = 1; gb.gridy = y++; add(txtCpf, gb);

        gb.gridx = 0; gb.gridy = y; add(lblData, gb);
        gb.gridx = 1; gb.gridy = y++; add(txtData, gb);

        gb.gridx = 0; gb.gridy = y; add(lblEmail, gb);
        gb.gridx = 1; gb.gridy = y++; add(txtEmail, gb);

        gb.gridx = 0; gb.gridy = y; add(lblTel, gb);
        gb.gridx = 1; gb.gridy = y++; add(txtTel, gb);

        gb.gridx = 0; gb.gridy = y; add(lblSexo, gb);
        gb.gridx = 1; gb.gridy = y++; add(masc, gb);
        gb.gridx = 2; gb.gridy = y - 1; add(fem, gb);

        gb.gridx = 0; gb.gridy = y++; add(btAtt, gb);
        gb.gridx = 1; gb.gridy = y - 1; add(btDel, gb);
        gb.gridx = 2; gb.gridy = y - 1; add(btVoltar, gb);

        // Botão buscar
        btnBuscar.addActionListener(e -> {
            String termo = txtPesquisa.getText();
            Cliente c = new ClienteDAO().buscarPorNomeOuCpf(termo);

            if (c != null) {
                txtId.setText(String.valueOf(c.getId()));
                txtNome.setText(c.getNome());
                txtCpf.setText(c.getCpfCnpj());
                txtData.setText(c.getDataNascimento());
                txtEmail.setText(c.getEmail());
                txtTel.setText(c.getTelefone());
                if (c.getSexo().equalsIgnoreCase("Masculino")) masc.setSelected(true);
                else fem.setSelected(true);
            } else {
                JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
            }
        });

        // Atualizar cliente
        btAtt.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                Cliente c = new Cliente();
                c.setId(id);
                c.setNome(txtNome.getText());
                c.setCpfCnpj(txtCpf.getText());
                c.setDataNascimento(txtData.getText());
                c.setEmail(txtEmail.getText());
                c.setTelefone(txtTel.getText());
                c.setSexo(masc.isSelected() ? "Masculino" : "Feminino");

                new ClienteDAO().atualizar(c);
                JOptionPane.showMessageDialog(null, "Atualizado!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Nenhum cliente selecionado para atualizar.");
            }
        });

        // Excluir cliente
        btDel.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());

                int confirm = JOptionPane.showConfirmDialog(null,
                        "Excluir cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    new ClienteDAO().excluir(id);
                    JOptionPane.showMessageDialog(null, "Excluído!");

                    // Limpar campos e pesquisa após exclusão para dar refresh visual
                    txtId.setText("");
                    txtNome.setText("");
                    txtCpf.setText("");
                    txtData.setText("");
                    txtEmail.setText("");
                    txtTel.setText("");
                    grupo.clearSelection();
                    txtPesquisa.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Nenhum cliente selecionado para excluir.");
            }
        });

        btVoltar.addActionListener(e -> {
            dispose();
            new TelaInicial();
        });

        setVisible(true);
    }
}
