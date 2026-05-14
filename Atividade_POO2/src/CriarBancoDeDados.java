import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class CriarBancoDeDados {
    public static void main(String[] args) {
        String sql = "CREATE DATABASE IF NOT EXISTS AtividadeDeSala";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("Base de dados 'AtividadeDeSala' verificada/criada com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao criar banco de dados: " + e.getMessage());
        }
    }
}