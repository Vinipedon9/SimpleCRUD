package repository;

import model.Pessoa;
import services.Validador;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class DeleteFromDatabase {
    public static void getDelete() throws SQLException {
        ArrayList<Pessoa> pessoas = SelectFromDatabase.getPessoas();
        Scanner leia = new Scanner(System.in);

        int contador = 1;
        for(Pessoa p : pessoas){
            System.out.println("""
                    [%d] %s""".formatted(p.id, p.nome));
            contador++;
        }
        System.out.println("Digite o ID do usuario que deseja deletar: ");
        String id_teste = leia.nextLine();

        int id = Validador.validadorID(id_teste, pessoas);


    }
}
