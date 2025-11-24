package ui;

import dao.ClienteDAO;
import java.awt.*;
import java.text.ParseException;
import javax.swing.*;
import javax.swing.text.MaskFormatter;
import model.Cliente;

public class TelaCadastro extends JFrame {

    // Campos como atributos da classe
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtData;
    private JTextField txtEmail;
    private JFormattedTextField txtTel;
    private JRadioButton masc;
    private JRadioButton fem;
    private ButtonGroup grupo;

    public TelaCadastro() {
        setTitle("Cadastrar Cliente");
        setSize(450, 430);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(new Color(225, 236, 255));
        GridBagConstraints gb = new GridBagConstraints();

        gb.insets = new Insets(8, 8, 8, 8);
        gb.fill = GridBagConstraints.HORIZONTAL;

        // ---------- TÍTULO ----------
        JLabel titulo = new JLabel("Cadastro de Cliente", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        gb.gridwidth = 2;
        gb.gridx = 0; gb.gridy = 0;
        painel.add(titulo, gb);
        gb.gridwidth = 1;

        // ---------- Nome ----------
        JLabel lblNome = new JLabel("Nome completo:");
        txtNome = new JTextField();
        gb.gridx = 0; gb.gridy = 1;
        painel.add(lblNome, gb);
        gb.gridx = 1;
        painel.add(txtNome, gb);

        // ---------- CPF / CNPJ ----------
        JLabel lblCpf = new JLabel("CPF / CNPJ:");
        txtCpf = new JTextField();
        gb.gridx = 0; gb.gridy = 2;
        painel.add(lblCpf, gb);
        gb.gridx = 1;
        painel.add(txtCpf, gb);

        // ---------- Data (DD/MM/AAAA) ----------
        JLabel lblData = new JLabel("Nascimento (DD/MM/AAAA):");
        txtData = new JTextField();
        gb.gridx = 0; gb.gridy = 3;
        painel.add(lblData, gb);
        gb.gridx = 1;
        painel.add(txtData, gb);

        // ---------- Email ----------
        JLabel lblEmail = new JLabel("Email:");
        txtEmail = new JTextField();
        gb.gridx = 0; gb.gridy = 4;
        painel.add(lblEmail, gb);
        gb.gridx = 1;
        painel.add(txtEmail, gb);

        // ---------- Telefone ----------
        JLabel lblTel = new JLabel("Telefone:");
        try {
            MaskFormatter mask = new MaskFormatter("(##) #####-####");
            mask.setPlaceholderCharacter('_');
            txtTel = new JFormattedTextField(mask);
        } catch (ParseException e) {
            txtTel = new JFormattedTextField();
        }
        gb.gridx = 0; gb.gridy = 5;
        painel.add(lblTel, gb);
        gb.gridx = 1;
        painel.add(txtTel, gb);

        // ---------- Sexo ----------
        JLabel lblSexo = new JLabel("Sexo:");
        masc = new JRadioButton("Masculino");
        fem = new JRadioButton("Feminino");
        masc.setBackground(new Color(225,236,255));
        fem.setBackground(new Color(225,236,255));
        grupo = new ButtonGroup();
        grupo.add(masc);
        grupo.add(fem);
        JPanel painelSexo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelSexo.setBackground(new Color(225,236,255));
        painelSexo.add(masc);
        painelSexo.add(fem);
        gb.gridx = 0; gb.gridy = 6;
        painel.add(lblSexo, gb);
        gb.gridx = 1;
        painel.add(painelSexo, gb);

        // ---------- Botões ----------
        JButton btnSalvar = new JButton("Salvar");
        JButton btnVoltar = new JButton("Voltar");
        btnSalvar.setBackground(new Color(100, 140, 255));
        btnSalvar.setForeground(Color.white);
        btnVoltar.setBackground(new Color(150, 150, 150));
        btnVoltar.setForeground(Color.white);
        JPanel botoes = new JPanel();
        botoes.setBackground(new Color(225,236,255));
        botoes.add(btnVoltar);
        botoes.add(btnSalvar);
        gb.gridx = 0; gb.gridy = 7;
        gb.gridwidth = 2;
        painel.add(botoes, gb);

        add(painel);

        // ---------- AÇÃO DO BOTÃO SALVAR ----------
        btnSalvar.addActionListener(e -> {

            // Validação do email
            if (!txtEmail.getText().matches("^[\\w.-]+@([\\w.-]+)\\.(com|com\\.br)$")) {
                JOptionPane.showMessageDialog(null, "Email inválido (.com ou .com.br)");
                return;
            }

            // Conversão da data
            String data = txtData.getText();
            String[] partes = data.split("/");
            if (partes.length != 3) {
                JOptionPane.showMessageDialog(null, "Formato de data inválido!");
                return;
            }
            String dataMysql = partes[2] + "-" + partes[1] + "-" + partes[0];

            // Criando objeto cliente
            Cliente c = new Cliente();
            c.setNome(txtNome.getText());
            c.setCpfCnpj(txtCpf.getText());
            c.setDataNascimento(dataMysql);
            c.setSexo(masc.isSelected() ? "Masculino" : "Feminino");
            c.setEmail(txtEmail.getText());
            c.setTelefone(txtTel.getText());

            new ClienteDAO().cadastrar(c);

            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");

            // ---------- LIMPAR CAMPOS ----------
            txtNome.setText("");
            txtCpf.setText("");
            txtData.setText("");
            txtEmail.setText("");
            txtTel.setText("");
            grupo.clearSelection();
        });

        // ---------- AÇÃO DO BOTÃO VOLTAR ----------
        btnVoltar.addActionListener(e -> {
            dispose();
            new TelaInicial();
        });

        setVisible(true);
    }
}
