package controller;

import database.ConectionFactory;
import database.CreateDatabase;
import database.CreateTables;
import model.Pessoa;
import repository.InsertIntoDatabase;
import repository.SelectFromDatabase;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner leia = new Scanner(System.in);

    public static void main(String[] args) throws SQLException {
        CreateDatabase.getDatabase();
        CreateTables.getTables();


        System.out.println("=============================");
        System.out.println("   PRODUCT CRUD SYSTEM v1.0  ");
        System.out.println("=============================");

        while (true) {
            System.out.println("\n=== MENU CRUD ===");
            System.out.println("1 - Criar pessoa");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            var opcao = Integer.parseInt(leia.nextLine());

            if (opcao == 0){
                break;
            }
            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome: ");
                    InsertIntoDatabase.getInsert(leia.nextLine());
                }
                case 2 -> {
                    ArrayList<Pessoa> pessoas = SelectFromDatabase.getPessoas();

                    System.out.println("╔══════════════════════════╗");
                    System.out.println("║      📋Lista de Pessoas  ║");
                    System.out.println("╚══════════════════════════╝");
                    System.out.println();

                    int contador = 1;
                    for(Pessoa p : pessoas) {
                        System.out.println("["+contador +"]" + "ID: "+ p.id+" nome: "+ p.nome);
                        contador++;
                    }
                }
            }
        }
    }

}