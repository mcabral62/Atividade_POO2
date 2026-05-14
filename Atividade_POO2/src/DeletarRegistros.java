import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeletarRegistros {
    public static void main(String[] args) {
        // Como usamos ON DELETE CASCADE na criação, deletar na tabela Alunos remove os
        // dados vinculados
        String sql = "DELETE FROM Alunos WHERE id = ?";

        try (Connection conn = DatabaseConnection.conectarComBase();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 1; i <= 5; i++) {
                ps.setInt(1, i);
                ps.executeUpdate();
            }
            System.out.println("5 registros deletados com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao deletar: " + e.getMessage());
        }
    }
}