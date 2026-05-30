package netcusoft.gestao_vendav2.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author leonel
 */
public class ConnectionBD {

    public static Connection conect() throws IOException {

        try {
            Properties properties = new Properties();
            InputStream entrar = ConnectionBD.class.getClassLoader().getResourceAsStream("config.properties");

            //InputStream entrar = ConnectionBD.class.getClassLoader().getResourceAsStream("config.properties");
            if (entrar == null) {
                // System.out.println("Arquivo de configuracao nao encontrado.");
                return null;
            }
            properties.load(entrar);
            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            // carregar o driver do MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            //retornando a conexao
            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
            return null;
        }

    }

    //fechar a conexao
    public static void fecharConexao(Connection con) {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("Conexao fechada com sucesso.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar a conexao: " + e.getMessage());
        }
    }

}
