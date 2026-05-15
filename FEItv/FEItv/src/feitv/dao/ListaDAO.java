package feitv.dao;

// Importamos a classe responsável por criar a conexão com o nosso banco
import feitv.connection.ConnectionFactory;

// Imports necessários para utilizar o drive JDBC
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

// ArrayList será usado para armazenar listas e vídeos retornados
import java.util.ArrayList;

public class ListaDAO {

    // Método responsável por listar todas as listas de um usuário especifico
    public ArrayList<String[]> listarListas(int usuarioId) {

        ArrayList<String[]> listas = new ArrayList<>();

        // SQL que busca as listas do usuário pelo ID q atribuimos a ele
        String sql = "SELECT id, nome FROM lista_reproducao WHERE usuario_id = ?";

        try {

            // criamos a conexão com o banco de dados
            Connection conexao = ConnectionFactory.getConnection();

            // perepara o comando SQL
            PreparedStatement stmt = conexao.prepareStatement(sql);

            // substitui o ? pelo ID do usuário
            stmt.setInt(1, usuarioId);

            // agora ele a consulta
            ResultSet rs = stmt.executeQuery();

            // enquanto existirem resultados vamos adicionando no ArrayList
            while (rs.next()) {

                String[] linha = {

                    String.valueOf(rs.getInt("id")),
                    rs.getString("nome")
                };

                listas.add(linha);
            }

            // fecha tudo
            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar listas: "
                    + e.getMessage()
            );
        }

        return listas;
    }

    // Método que cria uma nova lista
    public void criarLista(String nome, int usuarioId) {

        String sql =
                "INSERT INTO lista_reproducao (nome, usuario_id) VALUES (?, ?)";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // Define o nome da lista
            stmt.setString(1, nome);

            // Define o dono da lista
            stmt.setInt(2, usuarioId);

            // Executa o INSERT
            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao criar lista: "
                    + e.getMessage()
            );
        }
    }

    // Método que lista os vídeos de uma lista específica
    public ArrayList<String[]> listarVideosDaLista(int listaId) {

        ArrayList<String[]> videos = new ArrayList<>();

        // INNER JOIN junta as informações da tabela lista_video
        // com a tabela video
        String sql = """
                     SELECT v.nome, v.descricao, v.tipo, v.curtidas
                     FROM lista_video lv
                     INNER JOIN video v
                     ON lv.video_id = v.id
                     WHERE lv.lista_id = ?
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // define qual a lista a ser pesquisada
            stmt.setInt(1, listaId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                String[] linha = {

                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("tipo"),
                    String.valueOf(rs.getInt("curtidas"))

                };

                videos.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar vídeos da lista: "
                    + e.getMessage()
            );
        }

        return videos;
    }

    //  responsável por remover um vídeo da lista
    public void removerVideoDaLista(
            int listaId,
            String nomeVideo
    ) {

        String sql = """
                     DELETE FROM lista_video
                     WHERE lista_id = ?
                     AND video_id = (
                        SELECT id FROM video
                        WHERE nome = ?
                     )
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // Define a lista
            stmt.setInt(1, listaId);

            // Define o vídeo que será removido
            stmt.setString(2, nomeVideo);

            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao remover vídeo da lista: "
                    + e.getMessage()
            );
        }
    }

    // adicionar um vídeo em uma lista
    public void adicionarVideoNaLista(
            int listaId,
            String nomeVideo
    ) {

        String sql = """
                     INSERT INTO lista_video (lista_id, video_id)
                     VALUES (
                        ?,
                        (SELECT id FROM video WHERE nome = ?)
                     )
                     ON CONFLICT DO NOTHING
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // Define a lista onde o vídeo será inserido
            stmt.setInt(1, listaId);

            // Define o vídeo que será adicionado
            stmt.setString(2, nomeVideo);

            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao adicionar vídeo na lista: "
                    + e.getMessage()
            );
        }
    }

    // excluir uma lista inteira
    public void excluirLista(int listaId) {

        // primeiro removemos os vídeos da lista
        String sqlVideos =
                "DELETE FROM lista_video WHERE lista_id = ?";

        // depois removemos a própria lista
        String sqlLista =
                "DELETE FROM lista_reproducao WHERE id = ?";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            // remove todos os relacionamentos da lista com vídeos
            PreparedStatement stmtVideos =
                    conexao.prepareStatement(sqlVideos);

            stmtVideos.setInt(1, listaId);

            stmtVideos.executeUpdate();

            stmtVideos.close();

            // remove a lista
            PreparedStatement stmtLista =
                    conexao.prepareStatement(sqlLista);

            stmtLista.setInt(1, listaId);

            stmtLista.executeUpdate();

            stmtLista.close();

            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao excluir lista: "
                    + e.getMessage()
            );
        }
    }
}