package feitv.connection;

// todos imports necessários para fazer a conexão com o banco
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // cria e retornar a conexão com o PostgreSQL
    public static Connection getConnection() {

        try {

            // DriverManager faz a conexão utilizando:
            // endereço do nosso banco + usuário + senha
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/FEItv", // endereço do banco
                    "postgres", // usuário do PostgreSQL
                    "19022002" // senha do PostgreSQL
            );

        } catch (SQLException e) {

            // em caso erro na conexão lançamos uma mensagem para saber se o problema é o banco
            throw new RuntimeException("Erro na conexão", e);

        }
    }
}