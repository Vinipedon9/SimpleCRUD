package services;

import java.util.Scanner;

public class GraphicElements {
    public static void header(){
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║                                      ║");
        System.out.println("║   ██████╗██████╗██╗   ██╗██████╗    ║");
        System.out.println("║  ██╔════╝██╔══██╗██║   ██║██╔══██╗   ║");
        System.out.println("║  ██║     ██████╔╝██║   ██║██║  ██║   ║");
        System.out.println("║  ██║     ██╔══██╗██║   ██║██║  ██║   ║");
        System.out.println("║  ╚██████╗██║  ██║╚██████╔╝██████╔╝   ║");
        System.out.println("║   ╚═════╝╚═╝  ╚═╝ ╚═════╝ ╚═════╝   ║");
        System.out.println("║                                      ║");
        System.out.println("║         PRODUCT CRUD SYSTEM          ║");
        System.out.println("║               v1.0                   ║");
        System.out.println("║                                      ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    public static void headerDelete() {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║     🗑  Deletar Usuário       ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.println();
    }

    public static void headerReed() {
        System.out.println("╔══════════════════════════╗");
        System.out.println("║      📋Lista de Pessoas  ║");
        System.out.println("╚══════════════════════════╝");
        System.out.println();
    }



    public static void lines() {
        for (int i = 0; i < 30; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
