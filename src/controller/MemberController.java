package controller;

import model.Member;
import service.AdminService;
import service.FineService;
import service.LoanService;
import service.MemberService;

import java.sql.SQLException;
import java.util.Scanner;

public class MemberController {


    static Scanner scan = new Scanner(System.in);

    static String id; // whoever is logged in at the time
    public static void accountMenu(boolean active) throws SQLException {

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
                        if (p.getMembershipType().equals("standard")) {
                        System.out.println("Du är inloggad! Välkommen användare " + p.getId() + "\nLaddar menyn...");
                        active = false;
                        standardUserMenu(true); }
                    else if (p.getMembershipType().equals("premium")) { id = String.valueOf(p.getId()); // if true{
                        System.out.println("Du är inloggad! Välkommen premium användare " + p.getId() + "\nLaddar menyn...");
                        active = false;
                        premiumUserMenu(true);
                    }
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

    public static void standardUserMenu(boolean active) throws SQLException {

        while (active) {

            System.out.println("===Användarmeny===");
            System.out.println("1. Min Lånehistorik");
            System.out.println("2. Mina aktiva lån");
            System.out.println("3. Mina böter");
            System.out.println("4. Låna en bok");
            System.out.println("5. Lämna tillbaka en bok");
            System.out.println("6. Kontodetaljer");
            System.out.println("7. Ändra mina kontodetaljer");
            System.out.println("8. Logga ut");
            System.out.println("0. Avsluta programmet");

            System.out.println("Välj:");
            int choice = scan.nextInt();

            switch (choice) {
                case 1: LoanService.myOldLoans(id);
                break;
                case 2: LoanService.myActiveLoans(id);
                break;
                case 3: FineService.myFines(id);
                break;
                case 4: LoanService.makeLoan(id);
                break;
                case 5: LoanService.returnLoan(id,true);
                break;
                case 6: MemberService.checkSelf(true,id); // id is you
                break;
                case 7: MemberService.changeSelf(true,id);
                break;
                case 8: id =""; active = false; accountMenu(true);
                break;
                case 0: active = false; // simply ends
                default: System.out.println("Ogiltig input...");
            }
        }
    }
    public static void premiumUserMenu(boolean active) throws SQLException {

        while (active) {
        // what is different about premium users
            System.out.println("===Användarmeny===");
            System.out.println("1. Min Lånehistorik");
            System.out.println("2. Mina aktiva lån");
            System.out.println("3. Mina böter");
            System.out.println("3. Sök bok");
            System.out.println("3. Kolla böker efter kategorier");
            System.out.println("4. Låna en bok");
            System.out.println("5. Förlänga mina lån");
            System.out.println("6. Lämna tillbaka en bok");
            System.out.println("7. Kontodetaljer");
            System.out.println("8. Ändra mina kontodetaljer");
            System.out.println("9. Logga ut");
            System.out.println("0. Avsluta programmet");

            System.out.println("Välj:");
            int choice = scan.nextInt();

            switch (choice) {
                case 1: LoanService.myOldLoans(id);
                    break;
                case 2: LoanService.myActiveLoans(id);
                    break;
                case 3: FineService.myFines(id);
                    break;
                case 4: LoanService.makeLoan(id);
                    break;
                case 5: LoanService.extendLoan(id);
                break;
                case 6: LoanService.returnLoan(id,true);
                    break;
                case 7: MemberService.checkSelf(true,id); // id is you
                    break;
                case 8: MemberService.changeSelf(true,id);
                    break;
                case 9: id =""; active = false; accountMenu(true);
                    break;
                case 0: active = false; // simply ends
                default: System.out.println("Ogiltig input...");
            }
        }
    }
}
