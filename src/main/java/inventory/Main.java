package inventory;

import inventory.menu.ConsoleMenu;
import inventory.service.Inventory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        new ConsoleMenu(inventory, new Scanner(System.in)).run();
    }
}
