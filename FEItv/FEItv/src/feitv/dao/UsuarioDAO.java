package feitv.dao;

// classe responsavel pela conexao com o banco
import feitv.connection.ConnectionFactory;

// classe usuario usada para criar e retornar usuarios
import feitv.model.Usuario;

// imports do jdbc usados para trabalhar com sql
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// usado para armazenar os usuarios em lista
import java.util.ArrayList;

public class UsuarioDAO {

    // metodo responsavel por cadastrar um novo usuario
    public void cadastrar(Usuario usuario) {

        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";

        try {

            // abre a conexao com o banco
            Connection conexao = ConnectionFactory.getConnection();

            // prepara o comando sql
            PreparedStatement stmt = conexao.prepareStatement(sql);

            // substitui os ? pelos dados do usuario
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());

            // executa o insert no banco
            stmt.executeUpdate();

            // fecha a conexao depois de usar
            stmt.close();
            conexao.close();

            System.out.println("Usuário cadastrado com sucesso!");

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao cadastrar usuário: "
                    + e.getMessage()
            );
        }
    }

    // metodo responsavel pelo login
    public Usuario login(String email, String senha) {

        String sql =
                "SELECT * FROM usuario WHERE email = ? AND senha = ?";

        try {

            // abre conexao com o banco
            Connection conexao =
                    ConnectionFactory.getConnection();

            // prepara o sql
            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // coloca o email e senha digitados
            stmt.setString(1, email);
            stmt.setString(2, senha);

            // executa a busca
            ResultSet resultado = stmt.executeQuery();

            // verifica se encontrou algum usuario
            if (resultado.next()) {

                Usuario usuario = new Usuario(
                        resultado.getString("nome"),
                        resultado.getString("email"),
                        resultado.getString("senha")
                );

                // salva o id do usuario logado
                usuario.setId(resultado.getInt("id"));

                // verifica se ele é administrador
                usuario.setAdministrador(
                        resultado.getBoolean("administrador")
                );

                resultado.close();
                stmt.close();
                conexao.close();

                return usuario;
            }

            resultado.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao fazer login: "
                    + e.getMessage()
            );
        }

        // retorna null caso nao encontre usuario
        return null;
    }

    // metodo usado para listar todos os usuarios
    public ArrayList<String[]> listarUsuarios() {

        ArrayList<String[]> usuarios =
                new ArrayList<>();

        String sql = """
                     SELECT id, nome, email, administrador
                     FROM usuario
                     ORDER BY id
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            // percorre todos os usuarios encontrados
            while (rs.next()) {

                String[] linha = {

                    String.valueOf(rs.getInt("id")),
                    rs.getString("nome"),
                    rs.getString("email"),

                    // mostra admin ou usuario dependendo do valor boolean
                    rs.getBoolean("administrador")
                            ? "Admin"
                            : "Usuário"
                };

                usuarios.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar usuários: "
                    + e.getMessage()
            );
        }

        return usuarios;
    }

    // metodo que conta quantos usuarios existem cadastrados
    public int contarUsuarios() {

        String sql =
                "SELECT COUNT(*) AS total FROM usuario";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            // pega o valor total retornado pelo count
            if (rs.next()) {

                int total = rs.getInt("total");

                rs.close();
                stmt.close();
                conexao.close();

                return total;
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao contar usuários: "
                    + e.getMessage()
            );
        }

        // retorna 0 caso aconteça algum erro
        return 0;
    }
}