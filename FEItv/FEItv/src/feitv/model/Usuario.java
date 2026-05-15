package feitv.model;

public class Usuario {

    // nome do usuario
    private String nome;

    // email usado para login
    private String email;

    // senha do usuario
    private String senha;

    // id unico do usuario no banco
    private int id;

    // define se o usuario é administrador ou nao
    private boolean administrador;

    // retorna se o usuario é admin
    public boolean isAdministrador() {
        return administrador;
    }

    // altera o valor de administrador
    public void setAdministrador(boolean administrador) {
        this.administrador = administrador;
    }

    // construtor responsavel por criar um usuario
    public Usuario(
            String nome,
            String email,
            String senha
    ) {

        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    // retorna o nome do usuario
    public String getNome() {
        return nome;
    }

    // retorna o email do usuario
    public String getEmail() {
        return email;
    }

    // retorna a senha do usuario
    public String getSenha() {
        return senha;
    }

    // retorna o id do usuario
    public int getId() {
        return id;
    }

    // altera o id do usuario
    public void setId(int id) {
        this.id = id;
    }
}