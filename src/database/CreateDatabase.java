package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateDatabase {
    public static void getDatabase() throws SQLException {
        Connection conexao = ConectionFactory.getConnection();
        Statement stmt = conexao.createStatement();
        String sql_comand = """
        CREATE DATABASE IF NOT EXISTS JDBC_pratice
        """;

        stmt.execute(sql_comand);
        conexao.close();
    }
}
