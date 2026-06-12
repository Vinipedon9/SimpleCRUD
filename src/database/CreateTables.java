package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTables {
    public static void getTables() throws SQLException {
        Connection conexao = ConectionFactory.getConnection();
        Statement stmt = conexao.createStatement();

        String sqlComand = """
                CREATE TABLE IF NOT EXISTS pessoas(
                    id INT AUTO_INCREMENT NOT NULL UNIQUE PRIMARY KEY,
                    nome VARCHAR(255) NOT NULL
                );
                """;

        stmt.execute(sqlComand);
        conexao.close();
    }
}
