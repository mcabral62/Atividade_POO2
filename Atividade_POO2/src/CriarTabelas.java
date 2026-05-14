import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class CriarTabelas {
    public static void main(String[] args) {
        String sqlAlunos = "CREATE TABLE IF NOT EXISTS Alunos (" +
                "id INT PRIMARY KEY, " +
                "nome_completo VARCHAR(100) NOT NULL, " +
                "data_nascimento DATE, " +
                "cpf_rg VARCHAR(20) NOT NULL)";

        String sqlDadosAcad = "CREATE TABLE IF NOT EXISTS DadosAcademicos (" +
                "id_aluno INT PRIMARY KEY, " +
                "turma_serie VARCHAR(20), " +
                "curso_disciplina VARCHAR(50), " +
                "turno VARCHAR(20), " +
                "data_matricula DATE, " +
                "FOREIGN KEY (id_aluno) REFERENCES Alunos(id) ON DELETE CASCADE)";

        String sqlContato = "CREATE TABLE IF NOT EXISTS ContatoResidencia (" +
                "id_aluno INT PRIMARY KEY, " +
                "email VARCHAR(100), " +
                "telefone_whatsapp VARCHAR(20), " +
                "endereco TEXT, " +
                "FOREIGN KEY (id_aluno) REFERENCES Alunos(id) ON DELETE CASCADE)";

        try (Connection conn = DatabaseConnection.conectarComBase();
                Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sqlAlunos);
            stmt.executeUpdate(sqlDadosAcad);
            stmt.executeUpdate(sqlContato);

            System.out.println("Tabelas criadas com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }
}