import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LerRegistros {
    public static void main(String[] args) {
        // SQL com JOIN para buscar dados das 3 tabelas ao mesmo tempo
        String sql = "SELECT a.id, a.nome_completo, a.data_nascimento, a.cpf_rg, " +
                "d.turma_serie, d.curso_disciplina, d.turno, d.data_matricula, " +
                "c.email, c.telefone_whatsapp, c.endereco " +
                "FROM Alunos a " +
                "JOIN DadosAcademicos d ON a.id = d.id_aluno " +
                "JOIN ContatoResidencia c ON a.id = c.id_aluno";

        // Uso de try-with-resources para garantir proteção contra SQL Exception
        try (Connection conn = DatabaseConnection.conectarComBase();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("                     RELATÓRIO COMPLETO DE ALUNOS ATIVOS                        ");
            System.out.println("--------------------------------------------------------------------------------");

            while (rs.next()) {
                // Dados Básicos [cite: 38, 39]
                System.out.println("ALUNO: " + rs.getString("nome_completo") + " (ID: " + rs.getInt("id") + ")");
                System.out.println("IDENTIDADE: CPF/RG: " + rs.getString("cpf_rg") + " | Nasc: "
                        + rs.getString("data_nascimento"));

                // Dados Acadêmicos [cite: 42, 43, 44, 45]
                System.out.println(
                        "ACADÊMICO: " + rs.getString("curso_disciplina") + " (" + rs.getString("turma_serie") + ")");
                System.out.println(
                        "TURNO: " + rs.getString("turno") + " | Matriculado em: " + rs.getString("data_matricula"));

                // Contato e Residência [cite: 48, 49, 50]
                System.out.println(
                        "CONTATO: " + rs.getString("email") + " | Whats: " + rs.getString("telefone_whatsapp"));
                System.out.println("ENDEREÇO: " + rs.getString("endereco"));

                System.out.println("--------------------------------------------------------------------------------");
            }

        } catch (SQLException e) {
            // Proteção contra erros de SQL conforme solicitado
            System.err.println("Erro na leitura dos registros: " + e.getMessage());
        }
    }
}