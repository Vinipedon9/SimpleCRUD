package controller;

import database.ConectionFactory;
import database.CreateDatabase;
import database.CreateTables;
import model.Pessoa;
import repository.InsertIntoDatabase;
import repository.SelectFromDatabase;
import services.GUI;
import services.GraphicElements;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner leia = new Scanner(System.in);

    public static void main(String[] args) throws SQLException {
        CreateDatabase.getDatabase();
        CreateTables.getTables();

        GraphicElements.header();

        while (true) {
            int opcao = GUI.menu();
            if (opcao == 0) {
                break;
            }
            switch (opcao) {
                case 1 -> {
                    GUI.inserirPessoa();
                }
                case 2 -> {
                    GUI.verPessoas();
                }
                case 3 -> {
                    GUI.updatePessoas();
                }
                case 4 -> {
                    GUI.deletePessoas();
                }
            }
        }
    }

}