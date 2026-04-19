package controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class MainMenu { //creating our main menu
 // importing classes
    static AdminController adminController = new AdminController();
    static LoanController loanController = new LoanController();
    static MemberController memberController = new MemberController();

static boolean loggedIn = false;
    // it will connect to the rest of the controllers
    public static void main(String[] args) throws SQLException {

        boolean status = true;
        menu(status); // activate the menu on load

    }

    public static void menu(boolean status) throws SQLException {
            Scanner scan = new Scanner(System.in);
        while (status) {
            System.out.println("===Huvudmenyn===");
            System.out.println("1. Logga in som användare");
            System.out.println("2. Logga in som admin");
            System.out.println("3. Bokmeny");
            System.out.println("0. Avsluta ");
            System.out.println("Välj:");

            int choice = scan.nextInt();

            switch (choice) {
                case 1: status = false;
                    memberController.accountMenu(true); // from memberController class
                    break;
                case 2: status = false;
                    adminController.adminMenu(true);
                    break;
                case 3: status = false;
                BookController.bookMenu(true);
                    break;
                case 0: System.out.println("Adjö");
                    status = false; // closes the menu
            }
        }
    }
}
