package controller;

import service.BookService;
import service.MemberService;

import java.sql.SQLException;
import java.util.Scanner;

public class GuestController {

     static Scanner scan = new Scanner(System.in);

    public static void bookMenu(boolean active) throws SQLException {

        while(active) {
            System.out.println("===Bokmenyn===");
            System.out.println("1. Sök efter en bok");
            System.out.println("2. Bokkategorier");
            System.out.println("3. Låna en bok");
            System.out.println("4. Lämna tillbaka en bok");
            System.out.println("5. Skapa användarkonto");
            System.out.println("0. Gå tillbaka");
            System.out.println("Välj:");

            int choice = scan.nextInt();

            switch (choice) {
                case 1: System.out.println("Skriv titeln av boken du söker:");
                    String search = scan.next().trim();
                    BookService.findByTitle(search);
                    break;
                case 2: System.out.println("Alla kategorier:"); BookService.displayBooksByCategory();
                    break;
                case 3: System.out.println("Om du vill låna en bok, logga in eller skapa ett konto!");
                // put in method here later
                    break;
                case 4: System.out.println("För att lämna tillbaka din bok, logga in först");
                // put in method here later
                    break;
                case 5:
                    MemberService.validateCreate(true);
                    break;
                case 0: System.out.println("Går tillbaka...");
                active = false; MainMenu.menu(true);
                default: System.out.println("Felakti input");
            }
        }
    }
}
