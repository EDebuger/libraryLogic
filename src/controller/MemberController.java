package controller;

import model.Member;
import service.AdminService;
import service.MemberService;

import java.sql.SQLException;
import java.util.Scanner;

public class MemberController {


    static Scanner scan = new Scanner(System.in);

    static String id; // whoever is logged in at the time
    public void accountMenu(boolean active) throws SQLException {

        while(active) {

            System.out.println("===Användare-meny===");
            System.out.println("1. Logga in");
            System.out.println("0. Gå tillbaka");
            System.out.println("Välj:");

            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    Member p = MemberService.validateLogin(true);
                    if (p != null) { id = String.valueOf(p.getId()); // if true
                        if (p.getMembershipType() == "standard")
                        System.out.println("Du är inloggad! Välkommen användare " + p.getId() + "\nLaddar menyn...");
                        active = false;
                        standardUserMenu(true); }
                    else if (p != null) { id = String.valueOf(p.getId()); // if true
                        if (p.getMembershipType() == "premium")
                        System.out.println("Du är inloggad! Välkommen premium användare " + p.getId() + "\nLaddar menyn...");
                        active = false;
                        premiumUserMenu(true);
                    } else {
                        System.out.println("Inloggning misslyckades");
                        active = false; }// returns to menu with this
                    break;
                case 0:
                    System.out.println("Går tillbaka...");
                    active = false;
                    MainMenu.menu(true);
                default:
                    System.out.println("Oacceptabel input!");
            }

        }
    }

    public static void standardUserMenu(boolean active) {

        while (active) {

            System.out.println("===Användarmeny===");
            System.out.println("1. Min Lånehistorik");
            System.out.println("2. Mina aktiva lån");
            System.out.println("3. Mina böter");
            System.out.println("4. Låna en bok");
            System.out.println("5. Lämna tillbaka en bok");
            System.out.println("6. Kontodetaljer");
            System.out.println("7. Logga ut");
            System.out.println("0. Avsluta programmet");

            System.out.println("Välj:");
            int choice = scan.nextInt();

            switch (choice) {

            }
        }
    }
}
