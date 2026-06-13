package repository;

import database.ConectionFactory;
import model.Pessoa;
import services.GraphicElements;
import services.Validador;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class UpdateFromDatabase {
    public static void updatePessoas(int id, String nome) throws SQLException {
        Connection conexao = ConectionFactory.getConnection();
        String sqlComand = """
                UPDATE pessoas SET nome = ? WHERE id = ?;
                """;
        PreparedStatement stmt = conexao.prepareStatement(sqlComand);
        stmt.setString(1, nome);
        stmt.setInt(2, id);
        stmt.execute();

        System.out.println("Nome alterado com sucesso!");
        conexao.close();
    }
}
