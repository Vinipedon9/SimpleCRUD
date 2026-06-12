package repository;

import database.ConectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertIntoDatabase {
    public static void getInsert(String nome) throws SQLException {
        Connection conexao = ConectionFactory.getConnection();

        String sqlComand = """
                INSERT INTO pessoas (nome) VALUES
                (?);
                """;
        PreparedStatement stmt =conexao.prepareStatement(sqlComand);
        stmt.setString(1, nome);
        stmt.execute();
        conexao.close();
    }
}
