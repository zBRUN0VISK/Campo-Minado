import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BancoDados  {
    private static Connection estabelecerConexao() throws Exception {
        String url = "jdbc:sqlserver://127.0.0.1:57753;databaseName=campominado;encrypt=true;" +
                "trustServerCertificate=true";
        String user = "sa";
        String password = "campo123";

        try  {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexão bem-sucedida!");
            return conn;
        }catch(Exception e ){
            System.out.println(e.getMessage());
            throw e;
        }
    }
    public static int inserirBanco(String nome, int pontos, int tempo, int nivel ) throws Exception {
        String sql = "INSERT INTO Ranking (nome, pontos, tempo, nivel ) VALUES (?, ?, ?, ? )";
        Connection conn = estabelecerConexao();

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,nome);
            stmt.setInt(2,pontos);
            stmt.setInt(3,tempo);
            stmt.setInt(4, nivel);
            int linhas = stmt.executeUpdate();
            conn.close();
            return linhas;
        }catch (Exception e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }
    public static void mostrarTop10() throws Exception {
        String sql = "SELECT TOP 10 Nome, Pontos, Tempo, Nivel FROM Ranking ORDER BY Pontos DESC";

        Connection conn = estabelecerConexao();

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            var rs = stmt.executeQuery();

            System.out.println();
            System.out.println(Cor.AZUL + Cor.NEGRITO + "╔══════════════════════════════════╗" + Cor.RESETAR);
            System.out.println(Cor.AZUL + Cor.NEGRITO + "║            TOP 10 RANKING        ║" + Cor.RESETAR);
            System.out.println(Cor.AZUL + Cor.NEGRITO + "╚══════════════════════════════════╝" + Cor.RESETAR);
            System.out.println();

            // Cabeçalho agora com a coluna Posição
            System.out.println(
                    Cor.VERDE + Cor.NEGRITO +
                            String.format("%-8s %-20s %-10s %-10s %-12s",
                                    "Posição", "Nome", "Pontos", "Tempo", "Nivel") +
                            Cor.RESETAR
            );

            System.out.println(Cor.AZUL + "─────────────────────────────────────────────────────────────" + Cor.RESETAR);

            int posicao = 1; // contador

            while (rs.next()) {
                String nome = rs.getString("Nome");
                int pontos = rs.getInt("Pontos");
                int tempo = rs.getInt("Tempo");
                String nivel = rs.getString("Nivel");

                System.out.println(
                        Cor.BRANCO +
                                String.format("%-8d %-20s %-10d %-10d %-10s",
                                        posicao, nome, pontos, tempo, nivel) +
                                Cor.RESETAR
                );

                posicao++; // incrementa posição
            }

            System.out.println();
            System.out.println(Cor.AZUL + "Pressione ENTER para voltar ao menu..." + Cor.RESETAR);

            conn.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


}