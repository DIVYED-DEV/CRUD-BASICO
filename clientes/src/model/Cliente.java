package model;

public class Cliente {

    private int id;
    private String nome;
    private String cpfCnpj;
    private String dataNascimento;
    private String sexo;
    private String email;
    private String telefone;

    // ---------- ID ----------
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // ---------- Nome ----------
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    // ---------- CPF / CNPJ ----------
    public String getCpfCnpj() { return cpfCnpj; }
    public void setCpfCnpj(String cpfCnpj) { this.cpfCnpj = cpfCnpj; }

    // ---------- Data Nascimento ----------
    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    // ---------- Sexo ----------
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    // ---------- Email ----------
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // ---------- Telefone ----------
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}
