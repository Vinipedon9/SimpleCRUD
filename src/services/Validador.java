package services;

import model.Pessoa;
import repository.SelectFromDatabase;

import java.sql.SQLException;
import java.util.ArrayList;

import static services.GUI.leia;

public class Validador {

    public static boolean isNumeric(String valor) {
        if (valor == null || valor.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(valor);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public static boolean idExist(int id) throws SQLException {
        var valido = SelectFromDatabase.idExists(id);
        if (valido == 1) {
            return true;
        }
        return false;
    }

    public static int validadorID(String id_teste) throws SQLException {
        boolean isNumber = Validador.isNumeric(id_teste);
        while (!isNumber) {
            GraphicElements.lines();
            System.out.println("Erro! digite um valor numerico");
            System.out.print("Digite o ID do usuario que deseja alterar: ");
            id_teste = leia.nextLine();
            GraphicElements.lines();
            isNumber = Validador.isNumeric(id_teste);
        }

        int id = Integer.parseInt(id_teste);
        var valido = idExist(id);

        while (!valido) {
            GraphicElements.lines();
            System.out.println("  ❌  ID inválido! Tente novamente.");
            System.out.print("  👤  Digite o ID do usuário que deseja alterar: ");
            id_teste = leia.nextLine();

            isNumber = Validador.isNumeric(id_teste);
            while (!isNumber) {
                System.out.println("  ⚠️   Apenas números são aceitos!");
                System.out.print("  👤  Digite o ID do usuário que deseja alterar: ");
                id_teste = leia.nextLine();
                isNumber = Validador.isNumeric(id_teste);
            }

            id = Integer.parseInt(id_teste);
            valido = idExist(id);
            GraphicElements.lines();
        }

        return id;
    }
}
