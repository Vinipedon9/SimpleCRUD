package repository;

import database.ConectionFactory;
import model.Pessoa;

import java.sql.*;
import java.util.ArrayList;

public class SelectFromDatabase {
    public static ArrayList<Pessoa> getPessoas() throws SQLException {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        Connection conexao = ConectionFactory.getConnection();

        String sql_comand = """
        SELECT * FROM pessoas;
        
        """;

        Statement stmt = conexao.createStatement();
        ResultSet resultado = stmt.executeQuery(sql_comand);
        
        int id = 0;
        String nome = "";

        while (resultado.next()){
            id = resultado.getInt("id");
            nome = resultado.getString("nome");
            pessoas.add(new Pessoa(id, nome));
        }

        conexao.close();
        return pessoas;
    }
}
