package repository;

import database.ConectionFactory;
import model.Pessoa;
import services.GraphicElements;
import services.Validador;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class UpdateFromDatabase {
    public static void updatePessoas() throws SQLException {
        ArrayList<Pessoa> pessoas = SelectFromDatabase.getPessoas();
        Scanner leia = new Scanner(System.in);

        int contador = 1;
        for(Pessoa p : pessoas){
            System.out.println("""
                    [%d] %s""".formatted(contador, p.nome));
            contador++;
        }
        System.out.println("Digite o ID do usuario que deseja alterar: ");
        String id_teste = leia.nextLine();

        int id = Validador.validadorID(id_teste, pessoas);

        GraphicElements.lines();
        System.out.println("Nome atual: "+ pessoas.get(id - 1).nome);
        System.out.print("Digite o novo nome: ");
        String nome = leia.nextLine();
        GraphicElements.lines();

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
