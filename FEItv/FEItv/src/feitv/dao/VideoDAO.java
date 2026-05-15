package feitv.dao;

// classe responsavel pela conexao com o banco
import feitv.connection.ConnectionFactory;

// classe filme usada para cadastrar filmes
import feitv.model.Filme;

// imports do jdbc usados para trabalhar com sql
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

// usado para armazenar listas de videos
import java.util.ArrayList;

public class VideoDAO {

    // metodo responsavel por cadastrar um filme
    public void cadastrarFilme(Filme filme) {

        String sql = """
                     INSERT INTO video
                     (nome, descricao, tipo, duracao, curtidas)
                     VALUES (?, ?, ?, ?, ?)
                     """;

        try {

            // abre conexao com o banco
            Connection conexao =
                    ConnectionFactory.getConnection();

            // prepara o sql
            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // substitui os ? pelos dados do filme
            stmt.setString(1, filme.getNome());
            stmt.setString(2, filme.getDescricao());
            stmt.setString(3, "FILME");
            stmt.setInt(4, filme.getDuracao());
            stmt.setInt(5, filme.getCurtidas());

            // executa o insert
            stmt.executeUpdate();

            stmt.close();
            conexao.close();

            System.out.println("Filme cadastrado!");

        } catch (SQLException e) {

            System.out.println(
                    "Erro: " + e.getMessage()
            );
        }
    }

    // metodo que lista todos os videos cadastrados
    public ArrayList<String[]> listarVideos() {

        ArrayList<String[]> videos =
                new ArrayList<>();

        String sql = "SELECT * FROM video";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            // percorre todos os videos encontrados
            while (rs.next()) {

                String[] linha = {

                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("tipo"),
                    String.valueOf(
                            rs.getInt("curtidas")
                    )
                };

                videos.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar vídeos: "
                    + e.getMessage()
            );
        }

        return videos;
    }

    // metodo responsavel por buscar videos pelo nome
    public ArrayList<String[]> buscarVideosPorNome(String nome) {

        ArrayList<String[]> videos =
                new ArrayList<>();

        String sql =
                "SELECT * FROM video WHERE nome ILIKE ?";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            // adiciona % para permitir busca parcial
            stmt.setString(1, "%" + nome + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                String[] linha = {

                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("tipo"),
                    String.valueOf(
                            rs.getInt("curtidas")
                    )
                };

                videos.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao buscar vídeos: "
                    + e.getMessage()
            );
        }

        return videos;
    }

    // metodo que retorna os videos mais curtidos
    public ArrayList<String[]> listarMaisCurtidos() {

        ArrayList<String[]> videos =
                new ArrayList<>();

        String sql = """
                     SELECT nome, tipo, curtidas
                     FROM video
                     ORDER BY curtidas DESC
                     LIMIT 10
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                String[] linha = {

                    rs.getString("nome"),
                    rs.getString("tipo"),
                    String.valueOf(
                            rs.getInt("curtidas")
                    )
                };

                videos.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar mais curtidos: "
                    + e.getMessage()
            );
        }

        return videos;
    }

    // metodo que adiciona uma curtida no video
    public void curtirVideo(String nome) {

        String sql =
                "UPDATE video SET curtidas = curtidas + 1 WHERE nome = ?";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            stmt.setString(1, nome);

            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao curtir vídeo: "
                    + e.getMessage()
            );
        }
    }

    // metodo que remove uma curtida do video
    public void descurtirVideo(String nome) {

        String sql =
                "UPDATE video SET curtidas = curtidas - 1 WHERE nome = ? AND curtidas > 0";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            stmt.setString(1, nome);

            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao descurtir vídeo: "
                    + e.getMessage()
            );
        }
    }

    // metodo responsavel por favoritar videos
    public void favoritarVideo(
            int usuarioId,
            String nomeVideo
    ) {

        // busca o id do video pelo nome
        String buscarVideo =
                "SELECT id FROM video WHERE nome = ?";

        // insere o favorito na tabela favorito
        String inserirFavorito =
                "INSERT INTO favorito (usuario_id, video_id) VALUES (?, ?) ON CONFLICT DO NOTHING";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmtBusca =
                    conexao.prepareStatement(buscarVideo);

            stmtBusca.setString(1, nomeVideo);

            ResultSet rs =
                    stmtBusca.executeQuery();

            // verifica se encontrou o video
            if (rs.next()) {

                int videoId =
                        rs.getInt("id");

                PreparedStatement stmtFavorito =
                        conexao.prepareStatement(inserirFavorito);

                stmtFavorito.setInt(1, usuarioId);
                stmtFavorito.setInt(2, videoId);

                stmtFavorito.executeUpdate();

                stmtFavorito.close();
            }

            rs.close();
            stmtBusca.close();
            conexao.close();

        } catch (SQLException e) {

            // verifica se o favorito ja existe
            if (e.getMessage().contains("favorito_unico")) {

                System.out.println(
                        "Esse vídeo já está nos favoritos."
                );

            } else {

                System.out.println(
                        "Erro ao favoritar: "
                        + e.getMessage()
                );
            }
        }
    }

    // metodo responsavel por remover favorito
    public void removerFavorito(
            int usuarioId,
            String nomeVideo
    ) {

        String sql = """
                     DELETE FROM favorito
                     WHERE usuario_id = ?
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

            stmt.setInt(1, usuarioId);
            stmt.setString(2, nomeVideo);

            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao remover favorito: "
                    + e.getMessage()
            );
        }
    }

    // metodo que lista os favoritos do usuario
    public ArrayList<String[]> listarFavoritos(int usuarioId) {

        ArrayList<String[]> favoritos =
                new ArrayList<>();

        String sql = """
                     SELECT v.nome, v.descricao, v.tipo, v.curtidas
                     FROM favorito f
                     INNER JOIN video v ON f.video_id = v.id
                     WHERE f.usuario_id = ?
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            stmt.setInt(1, usuarioId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                String[] linha = {

                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getString("tipo"),
                    String.valueOf(
                            rs.getInt("curtidas")
                    )
                };

                favoritos.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar favoritos: "
                    + e.getMessage()
            );
        }

        return favoritos;
    }

    // metodo usado pelo admin para cadastrar videos
    public void cadastrarVideo(
            String nome,
            String descricao,
            String tipo
    ) {

        String sql = """
                     INSERT INTO video
                     (nome, descricao, tipo, curtidas)
                     VALUES (?, ?, ?, ?)
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            stmt.setString(3, tipo.toUpperCase());
            stmt.setInt(4, 0);

            stmt.executeUpdate();

            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao cadastrar vídeo: "
                    + e.getMessage()
            );
        }
    }

    // metodo usado para excluir videos
    public void excluirVideo(String nomeVideo) {

        // remove o video das listas
        String sqlListaVideo = """
                               DELETE FROM lista_video
                               WHERE video_id = (
                                   SELECT id FROM video WHERE nome = ?
                               )
                               """;

        // remove dos favoritos
        String sqlFavorito = """
                             DELETE FROM favorito
                             WHERE video_id = (
                                 SELECT id FROM video WHERE nome = ?
                             )
                             """;

        // remove o video principal
        String sqlVideo =
                "DELETE FROM video WHERE nome = ?";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmtLista =
                    conexao.prepareStatement(sqlListaVideo);

            stmtLista.setString(1, nomeVideo);

            stmtLista.executeUpdate();

            stmtLista.close();

            PreparedStatement stmtFavorito =
                    conexao.prepareStatement(sqlFavorito);

            stmtFavorito.setString(1, nomeVideo);

            stmtFavorito.executeUpdate();

            stmtFavorito.close();

            PreparedStatement stmtVideo =
                    conexao.prepareStatement(sqlVideo);

            stmtVideo.setString(1, nomeVideo);

            stmtVideo.executeUpdate();

            stmtVideo.close();

            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao excluir vídeo: "
                    + e.getMessage()
            );
        }
    }

    // metodo que retorna os 5 videos mais curtidos
    public ArrayList<String[]> listarTop5Videos() {

        ArrayList<String[]> videos =
                new ArrayList<>();

        String sql = """
                     SELECT nome, tipo, curtidas
                     FROM video
                     ORDER BY curtidas DESC
                     LIMIT 5
                     """;

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            ResultSet rs =
                    stmt.executeQuery();

            while (rs.next()) {

                String[] linha = {

                    rs.getString("nome"),
                    rs.getString("tipo"),
                    String.valueOf(
                            rs.getInt("curtidas")
                    )
                };

                videos.add(linha);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (SQLException e) {

            System.out.println(
                    "Erro ao listar top 5: "
                    + e.getMessage()
            );
        }

        return videos;
    }

    // metodo que conta quantos videos existem
    public int contarVideos() {

        String sql =
                "SELECT COUNT(*) AS total FROM video";

        try {

            Connection conexao =
                    ConnectionFactory.getConnection();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            ResultSet rs =
                    stmt.executeQuery();

            // pega o total retornado pelo count
            if (rs.next()) {

                int total =
                        rs.getInt("total");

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
                    "Erro ao contar vídeos: "
                    + e.getMessage()
            );
        }

        // retorna 0 caso aconteça erro
        return 0;
    }
}