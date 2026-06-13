package repository;

import database.ConectionFactory;
import model.Pessoa;
import services.Validador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class DeleteFromDatabase {
    public static void getDelete(int id) throws SQLException {
        Connection conexao = ConectionFactory.getConnection();

        String sqlComand = """
                DELETE FROM pessoas
                WHERE id = ?;
                """;

        PreparedStatement stmt = conexao.prepareStatement(sqlComand);
        stmt.setInt(1, id);
        stmt.execute();
        System.out.println("Pessoa deletada!");
        conexao.close();
    }
}
