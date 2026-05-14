public class TesteConexao {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver encontrado com sucesso!");
        }

        catch (ClassNotFoundException e) {
            System.out.println("Driver NAO encontrado! Verifique o Referenced Libraries.");
            e.printStackTrace();
        }
    }

}
