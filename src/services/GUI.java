package services;

import model.Pessoa;
import repository.DeleteFromDatabase;
import repository.InsertIntoDatabase;
import repository.SelectFromDatabase;
import repository.UpdateFromDatabase;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class GUI {
    static Scanner leia = new Scanner(System.in);

    public static int menu() {

        Scanner leia = new Scanner(System.in);

        System.out.println("=============================");
        System.out.println("   PRODUCT CRUD SYSTEM v1.0  ");
        System.out.println("=============================");


        System.out.println("\n=== MENU CRUD ===");
        System.out.println("1 - Criar pessoa");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
        var opcao = Integer.parseInt(leia.nextLine());
        return opcao;

    }

    public static void inserirPessoa() throws SQLException {
        GraphicElements.lines();
        System.out.print("Nome: ");
        InsertIntoDatabase.getInsert(leia.nextLine());

        System.out.println("Pessoa criada com sucesso!");
    }

    public static boolean alert(String nome) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         ⚠  CONFIRMAR EXCLUSÃO  ⚠     ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  Item: %-30s║%n", nome);
        System.out.println("║                                      ║");
        System.out.println("║  Esta ação é PERMANENTE e não pode   ║");
        System.out.println("║  ser desfeita!                       ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  Tem certeza que deseja excluir?     ║");
        System.out.println("║  [S] Sim, excluir   [N] Cancelar     ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  Sua escolha: (s/n) ");
        String escolha = leia.nextLine().toLowerCase();

        if (escolha.equals("s")) {
            return true;
        }
        return false;
    }


    public static void verPessoas() throws SQLException {
        ArrayList<Pessoa> pessoas = SelectFromDatabase.getPessoas();
        GraphicElements.lines();
        GraphicElements.headerReed();
        int contador = 1;
        for (Pessoa p : pessoas) {
            System.out.println("[" + contador + "]" + "ID: " + p.id + " nome: " + p.nome);
            contador++;
        }
    }

    public static void updatePessoas() throws SQLException {
        UpdateFromDatabase.updatePessoas();
    }

    public static void deletePessoas() throws SQLException {
        DeleteFromDatabase.getDelete();
    }
}


