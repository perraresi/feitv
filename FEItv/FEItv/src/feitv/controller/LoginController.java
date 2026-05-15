package feitv.controller;

// importamos o UsuarioDAO porque ele é responsável por consultar os dados do usuário no banco de dados (mudou FEItv --> feitv)
import feitv.dao.UsuarioDAO;

// importamos a classe Usuario para retornar o usuário encontrado
import feitv.model.Usuario;

public class LoginController {

    // responsável por realizar o login dos usuario
    public Usuario fazerLogin(String email, String senha) {

        // cria um DAO para acessar o banco de dados
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // chama o método de login e retornamos o usuário encontrado (caso n encontre vai retornar null)
        return usuarioDAO.login(email, senha);
    }
}