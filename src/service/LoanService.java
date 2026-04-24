package service;

import controller.MemberController;
import dto.LoanDTO;
import dto.MemberDTO;
import repository.LoanRepo;
import repository.MemberRepo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class LoanService {

    static Scanner scan = new Scanner(System.in);

    public static void activeLoans() throws SQLException {

        ArrayList<LoanDTO> activeLoans = LoanRepo.getActiveLoans();
        if (activeLoans != null) {
            for (LoanDTO loan : activeLoans) {
                System.out.println("Lån "+loan.getLoanId()+" - Bok: ["+loan.getBookId()+"] "+loan.getLoanTitle()+" loaned by member "+loan.getMemberId()+" on "+loan.getLoanDate()+", due "+loan.getDueDate()); // displays them
            }
        } else {System.out.print("Finns ej aktiva lån");}

    }
    public static void myActiveLoans(String id) throws SQLException {

        int i = Integer.parseInt(id);
        ArrayList<LoanDTO> activeLoans = LoanRepo.getMyActiveLoans(i);
        if (!activeLoans.isEmpty()) {
            for (LoanDTO loan : activeLoans) {
                System.out.println("Lån "+loan.getLoanId()+" - Bok: ["+loan.getBookId()+"] "+loan.getLoanTitle()); // displays them
            System.out.println("  loaned by member "+loan.getMemberId()+" on "+loan.getLoanDate()+", due "+loan.getDueDate());
            System.out.println("");
            }
        } else {System.out.println("Finns ej aktiva lån");}

    }
    public static void myOldLoans(String id) throws SQLException {

        int i = Integer.parseInt(id);
        ArrayList<LoanDTO> activeLoans = LoanRepo.getMyOldLoans(i);
        if (activeLoans != null) {
            for (LoanDTO loan : activeLoans) {
                System.out.println("Lån "+loan.getLoanId()+" - Bok: ["+loan.getBookId()+"] "+loan.getLoanTitle()+" loaned by member "+loan.getMemberId()+" on "+loan.getLoanDate()+", due "+loan.getDueDate()); // displays them
            }
        } else {System.out.println("Hittade inte dina gamla lån :(");}

    }

    public static void makeLoan(String id) throws SQLException{

        int i = Integer.parseInt(id);

        System.out.println("Tillgängliga böcker:");
        BookService.availableBookDTOs(); // displays available books
        // books shown can be changed later if i want to code the function to reserve a book
        System.out.print("Skriv id:et av boken du vill låna:");
        int c = scan.nextInt();
        boolean check = LoanRepo.makeLoan(i,c);

        if (check) {
            System.out.println("Bok:"+c+" är lånad!");
        } else {System.out.println("Lån gick ej, skrev du in rätt?");}

        System.out.println("Återvänder...");
    }
    public static String returnLoan(String id, boolean active) throws SQLException{

        int i = Integer.parseInt(id);

        while (active) {
            System.out.println("Böcker du lånar just nu:");
            myActiveLoans(id); // displays books you've borrowed currently
            // books shown can be changed later if i want to code the function to reserve a book
            System.out.print("Skriv lånid:et av boken du ska lämna tillbaka:");
            int c = scan.nextInt();
            boolean check = LoanRepo.returnLoan(c);

            if (check) {
                System.out.println("Lån:" + c + " blev återlämnad!");
            } else {
                System.out.print("Gick inte, försök?");
                System.out.println("1 - Ja");
                System.out.println("2 - Nej");
                System.out.println("Välj:");
                int choice = scan.nextInt();

                switch (choice) {
                    case 1: continue;
                    case 2: active = false; return "Färdigt";
                    default: System.out.print("Felaktig input!");
                }
            }
        } return "Återvänder...";
    }

    public static boolean extendLoan(String id) throws SQLException {

        int i = Integer.parseInt(id);
        System.out.println("Hämtar nuvarande lån...");
        ArrayList<LoanDTO> loans = LoanRepo.getMyActiveLoans(i);
        if (loans != null) {
            System.out.println("Hämtat:");
            for (LoanDTO loan : loans) {
                System.out.println(loan.toString());
            }
            System.out.println("Skriv id av lånet du ville förlänga:"); int e = scan.nextInt();
            boolean confirm = LoanRepo.extendLoan(i); LoanDTO loaned=null;
            for (LoanDTO loan : loans) {if (loan.getLoanId()==e) {loaned = loan;}}
            if (confirm) {   assert loaned != null;
                System.out.println("Lån "+loaned.getLoanId()+" För boken "+loaned.getLoanTitle()+"Har blivit förlängd");
                return true;
            } else {System.out.println("Lyckades ej förlänga!"); return false;}

        } else {System.out.println("Inga aktiva lån"); return false;}
    }
}
