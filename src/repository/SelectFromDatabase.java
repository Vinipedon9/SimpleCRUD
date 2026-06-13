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

    public static Pessoa searchPessoaId(int id) throws SQLException {
        Connection conexao = ConectionFactory.getConnection();
        String sqlComand = """
                SELECT * FROM pessoas
                WHERE id = ?;
                """;

        PreparedStatement stmt = conexao.prepareStatement(sqlComand);
        stmt.setInt(1, id);
        ResultSet resultado = stmt.executeQuery();

        Pessoa pessoa = null;
        String nome = "";
        while (resultado.next()) {
            id = resultado.getInt("id");
            nome = resultado.getString("nome");
            pessoa = new Pessoa(id, nome);
        }
        conexao.close();

        return pessoa;
    }

    public static int idExists(int id) throws SQLException {
        Connection conexao = ConectionFactory.getConnection();
        String sqlComand = """
                SELECT EXISTS(SELECT 1 FROM pessoas WHERE id = ?) AS exist;
                """;
        PreparedStatement stmt = conexao.prepareStatement(sqlComand);
        stmt.setInt(1, id);
        ResultSet resultado = stmt.executeQuery();

        int valido = 0;
        while (resultado.next()) {
            valido = resultado.getInt("exist");
        }
        conexao.close();
        return valido;
    }
}
