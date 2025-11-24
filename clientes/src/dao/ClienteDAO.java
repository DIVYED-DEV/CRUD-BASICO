package dao;

import database.Conexao;
import java.sql.*;
import java.util.ArrayList;
import model.Cliente;

public class ClienteDAO {

    // ---------- Cadastrar Cliente ----------
    public void cadastrar(Cliente c) {
        String sql = "INSERT INTO cliente(nome, cpf_cnpj, data_nascimento, sexo, email, telefone) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = Conexao.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpfCnpj());
            stmt.setString(3, c.getDataNascimento());
            stmt.setString(4, c.getSexo());
            stmt.setString(5, c.getEmail());
            stmt.setString(6, c.getTelefone());

            stmt.execute();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    // ---------- Listar Clientes ----------
    public ArrayList<Cliente> listar() {
        String sql = "SELECT * FROM cliente";
        ArrayList<Cliente> lista = new ArrayList<>();

        try {
            Connection con = Conexao.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cliente c = new Cliente();

                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setCpfCnpj(rs.getString("cpf_cnpj"));
                c.setDataNascimento(rs.getString("data_nascimento"));
                c.setSexo(rs.getString("sexo"));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));

                lista.add(c);
            }

            return lista;

        } catch (Exception e) {
            System.out.println("Erro ao listar: " + e.getMessage());
            return null;
        }
    }

    // ---------- Atualizar Cliente ----------
    public void atualizar(Cliente c) {
        String sql = "UPDATE cliente SET nome=?, cpf_cnpj=?, data_nascimento=?, sexo=?, email=?, telefone=? WHERE id=?";

        try {
            Connection con = Conexao.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getCpfCnpj());
            stmt.setString(3, c.getDataNascimento());
            stmt.setString(4, c.getSexo());
            stmt.setString(5, c.getEmail());
            stmt.setString(6, c.getTelefone());
            stmt.setInt(7, c.getId());

            stmt.execute();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    // ---------- Excluir Cliente ----------
    public void excluir(int id) {
        String sql = "DELETE FROM cliente WHERE id=?";

        try {
            Connection con = Conexao.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.execute();
            stmt.close();

        } catch (Exception e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        }
    }

    public Cliente buscarPorNomeOuCpf(String termo) {
    String sql = "SELECT * FROM cliente WHERE nome = ? OR cpf_cnpj = ?";
    Cliente c = null;

    try (Connection con = Conexao.conectar();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, termo);
        stmt.setString(2, termo);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            c = new Cliente();
            c.setId(rs.getInt("id"));
            c.setNome(rs.getString("nome"));
            c.setCpfCnpj(rs.getString("cpf_cnpj"));
            c.setDataNascimento(rs.getString("data_nascimento"));
            c.setSexo(rs.getString("sexo"));
            c.setEmail(rs.getString("email"));
            c.setTelefone(rs.getString("telefone"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return c;
}

}
