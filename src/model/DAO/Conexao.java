
package model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// classe que faz a conexao com o banco de dados
public class Conexao {

    static String url = "jdbc:postgresql://localhost:5432/DBMVC";
    static String usuario = "postgres";
    static String senha = "postgres";

    public Connection conectaBD() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, usuario, senha);

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver não encontrado: " + e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar: " + e.getMessage());
        }
    }
}