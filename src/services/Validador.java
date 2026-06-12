package services;

import model.Pessoa;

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

    public static int validadorID(String id_teste, ArrayList<Pessoa> pessoas) {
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
        while (id > pessoas.size() || id < 1) {
            GraphicElements.lines();
            System.out.println("Erro! digite um id valido");
            System.out.println("Digite o ID do usuario que deseja alterar: ");
            id_teste = leia.nextLine();
            GraphicElements.lines();
            isNumber = Validador.isNumeric(id_teste);

            while (!isNumber) {
                GraphicElements.lines();
                System.out.println("Erro! digite um valor numerico");
                System.out.println("Digite o ID do usuario que deseja alterar: ");
                id_teste = leia.nextLine();
                GraphicElements.lines();
                isNumber = Validador.isNumeric(id_teste);
            }

            id = Integer.parseInt(id_teste);
        }
        return id;
    }
}
