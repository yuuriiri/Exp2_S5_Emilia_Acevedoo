package com.duoc.gestioninventario.app;

import com.duoc.gestioninventario.model.Inventario;
import com.duoc.gestioninventario.vista.MenuPrincipal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        Main app = new Main();
        app.ejecutar(scanner);
        }
    }

    public void ejecutar(Scanner scanner) {
        Inventario inventario = new Inventario(scanner);
        MenuPrincipal menuPrincipal = new MenuPrincipal(inventario, scanner);
        menuPrincipal.menuInteractivo();
    }
}
