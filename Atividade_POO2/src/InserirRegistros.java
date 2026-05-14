
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InserirRegistros {
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.conectarComBase()) {
            conn.setAutoCommit(false); // Transação para garantir consistência entre as 3 tabelas

            String sql1 = "INSERT INTO Alunos (id, nome_completo, data_nascimento, cpf_rg) VALUES (?, ?, ?, ?)";
            String sql2 = "INSERT INTO DadosAcademicos (id_aluno, turma_serie, curso_disciplina, turno, data_matricula) VALUES (?, ?, ?, ?, ?)";
            String sql3 = "INSERT INTO ContatoResidencia (id_aluno, email, telefone_whatsapp, endereco) VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps1 = conn.prepareStatement(sql1);
                    PreparedStatement ps2 = conn.prepareStatement(sql2);
                    PreparedStatement ps3 = conn.prepareStatement(sql3)) {

                for (int i = 1; i <= 8; i++) {
                    // Alunos
                    ps1.setInt(1, i);
                    ps1.setString(2, "Aluno" + i);
                    ps1.setString(3, "2000-01-0" + i);
                    ps1.setString(4, "12345678" + i);
                    ps1.executeUpdate();

                    // Dados Acadêmicos
                    ps2.setInt(1, i);
                    ps2.setString(2, "7º Semestre");
                    ps2.setString(3, "Ciência da Computação");
                    ps2.setString(4, "Noite");
                    ps2.setString(5, "2026-05-12");
                    ps2.executeUpdate();

                    // Contato
                    ps3.setInt(1, i);
                    ps3.setString(2, "aluno" + i + "@email.com");
                    ps3.setString(3, "6799999000" + i);
                    ps3.setString(4, "Rua Exemplo, " + i + "00");
                    ps3.executeUpdate();
                }
                conn.commit();
                System.out.println("8 registros inseridos com sucesso!");
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.err.println("Erro na inserção: " + e.getMessage());
        }
    }
}