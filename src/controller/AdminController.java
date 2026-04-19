package controller;

import dto.BookDTO;
import dto.MemberDTO;
import model.Admin;
import model.Book;
import model.Loan;
import dto.LoanDTO;
import model.Member;
import repository.BookRepo;
import repository.LoanRepo;
import repository.MemberRepo;
import service.*;
import service.AdminService.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class AdminController {

    //menu
    static String id; // whoever is logged in at the time

    public static void adminMenu(boolean active) throws SQLException {

        while (active) {
            System.out.println("===Admin-meny===");
            System.out.println("1. Logga in");
            System.out.println("0. Gå tillbaka");
            System.out.println("Välj:");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    Admin p = AdminService.validateLogin(true);
                    if (p != null) { // if true
                        if (p.getAdminType() == "regular") { id = String.valueOf(p.getId());
                            System.out.println("Du är inloggad! Välkommen admin " + p.getId() + "\nLaddar menyn...");
                        active = false;
                        loggedInAdminMenu(true); }
                        else if (p.getAdminType() == "head") { id = String.valueOf(p.getId());
                            System.out.println("Du är inloggad! Välkommen huvudadmin " + p.getId() + "\nLaddar menyn...");
                            active = false;
                            loggedInAdminHeadMenu(true); }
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
 // soley for the head admin
    public static void loggedInAdminHeadMenu(boolean active) throws SQLException {

        while (active) {
            System.out.println("===Admin meny===");
            System.out.println("1. Kontodetaljer");
            System.out.println("2. Lista av aktiva användare");
            System.out.println("3. Lista av aktiva lån");
            System.out.println("4. Botmeny");
            System.out.println("5. Bokmeny");
            System.out.println("6. Radera en användare");
            System.out.println("7. Hantera admins");
            System.out.println("8. Kontodetaljer");
            System.out.println("9. Logga ut");
            System.out.println("0. Avsluta programmet");
            System.out.println("Välj:");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    break;

                case 2: ArrayList<MemberDTO>  activeMembers = MemberRepo.getActiveMembers();
                    if (activeMembers != null) { // it means we got a list back
                        for (MemberDTO member: activeMembers) {
                            member.toString(); // displays all | for now the data is not manipulated
                        }
                    } else {System.out.println("Finns ej aktiva användare");}
                    break;

                case 3: ArrayList<LoanDTO> activeLoans = LoanRepo.getActiveLoans();
                    if (activeLoans != null) {
                        for (LoanDTO loan : activeLoans) {
                            System.out.println("Bok: ["+loan.getBookId()+"] "+loan.getLoanTitle()+" loaned by member "+loan.getMemberId()+" on "+loan.getLoanDate()+", due "+loan.getDueDate()); // displays them
                        }
                    }
                    break;

                case 4: adminFineMenu(true);
                    break;
                case 5: adminBookMenu(true);
                    break;
                case 6: MemberService.removeActiveMember();
                    break;
                case 7: active = false; manageAdminsMenu(true);
                break;
                case 8: AdminService.checkAdmin(true,id);
                case 9: System.out.println("Loggar ut...");
                    id = ""; active = false; adminMenu(true);
                    break;
                case 0: System.out.println("Går tillbaka...");
                    active = false; MainMenu.menu(true);
                default: System.out.println("Oacceptabel input!");
            }
        }
    }
    public static void manageAdminsMenu(boolean active) throws SQLException {
        Scanner scan = new Scanner(System.in);
        while (active) {

            System.out.println("===Hantering av admins===");
            System.out.println("1. Kolla alla aktiva admins");
            System.out.println("2. Sök efter en admin");
            System.out.println("3. Ta bort en admin");
            System.out.println("0. Gå tillbaka");
            System.out.println("Välj:");

            int choice = scan.nextInt();

            switch (choice) { // looks cleaner when everything is done in the other layers
                case 1: AdminService.getActiveAdmins(true);
                break;
                case 2: AdminService.searchAdmin(true);
                break;
                case 3: AdminService.deleteAdmin(true);
                break;
                case 0: active = false; loggedInAdminHeadMenu(true);
            }
        }
    }

    // for the regular admins
    public static void loggedInAdminMenu(boolean active) throws SQLException {

        while (active) {
            System.out.println("===Admin meny===");
            System.out.println("1. Kontodetaljer");
            System.out.println("2. Lista av aktiva användare");
            System.out.println("3. Lista av aktiva lån");
            System.out.println("4. Botmeny");
            System.out.println("5. Bokmeny");
            System.out.println("6. Radera en användare");
            System.out.println("7. Kontodetaljer");
            System.out.println("8. Logga ut");
            System.out.println("0. Avsluta programmet");
            System.out.println("Välj:");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                break;

                case 2: ArrayList<MemberDTO>  activeMembers = MemberRepo.getActiveMembers();
                    if (activeMembers != null) { // it means we got a list back
                        for (MemberDTO member: activeMembers) {
                            member.toString(); // displays all | for now the data is not manipulated
                        }
                    } else {System.out.println("Finns ej aktiva användare");}
                    break;

                case 3: ArrayList<LoanDTO> activeLoans = LoanRepo.getActiveLoans();
                    if (activeLoans != null) {
                        for (LoanDTO loan : activeLoans) {
                            System.out.println("Bok: ["+loan.getBookId()+"] "+loan.getLoanTitle()+" loaned by member "+loan.getMemberId()+" on "+loan.getLoanDate()+", due "+loan.getDueDate()); // displays them
                        }
                    }
                    break;

                case 4: adminFineMenu(true);
                    break;
                case 5: adminBookMenu(true);
                    break;
                case 6: MemberService.removeActiveMember();
                break;
                case 7: System.out.println("Loggar ut...");
                    id = ""; active = false; adminMenu(true);
                    break;
                case 0: System.out.println("Går tillbaka...");
                active = false; MainMenu.menu(true);
                default: System.out.println("Oacceptabel input!");
            }
        }
    }

    public static void adminBookMenu(boolean active) throws SQLException {

        while (active) {
            System.out.println("===Bokmeny [Admin]===");
            System.out.println("1. Lista av alla böcker");
            System.out.println("2. Lista av tillgängliga böcker");
            System.out.println("3. Lägg till en bok");
            System.out.println("4. Ta bort en bok");
            System.out.println("5. Redigera en bok");
            System.out.println("6. Alternativ för kategorier");
            System.out.println("0. Avsluta programmet");
            System.out.println("Välj:");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1: ArrayList<BookDTO>  allBooks = BookRepo.getAllBookDTOs();
                    if (allBooks != null) { // it means we got a list back
                        for (BookDTO book: allBooks) {
                            book.toString(); // displays all | for now the data is not manipulated
                        }
                    } else {System.out.println("Fick inga böcker :(");}
                    break;

                case 2: ArrayList<BookDTO>  availableBooks = BookRepo.getAvailableBookDTOs();
                    if (availableBooks != null) { // it means we got a list back
                        for (BookDTO book: availableBooks) {
                            book.toString(); // displays all | for now the data is not manipulated
                        }
                    } else {System.out.println("Fick inga böcker :(");}
                    break;

                case 3: try {BookService.addBook();} catch (RuntimeException e) {
                    throw new RuntimeException(e);
                }
                    break;

                case 4:
                    BookService.deleteByTitle();
                    break;

                case 5: System.out.println("Vilken bok vill du ändra?");
                System.out.println("Skriv titel:"); String title = scan.next();
                    Book book = BookService.findByTitle(title); // Retrieves first before you can change
                    try {editBookMenu(book, true);} catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;

                case 6: categoryMenu(true);
                break;
                case 0: System.out.println("Går tillbaka...");
                    active = false; MainMenu.menu(true);
                default: System.out.println("Oacceptabel input!");
            }
        }
    }

    public static void editBookMenu(Book book, boolean active) throws SQLException {

        while (active) {
            System.out.println("===Vad vill du ändra?===");

            System.out.println("1-Titel");
            System.out.println("2-ISBN");
            System.out.println("3-Utsläppsår");
            System.out.println("0-Gå ut");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Ändra till:");
                    try {book.setTitle(scan.nextLine().trim());} catch (RuntimeException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 2:
                    System.out.print("Ändra till:"); String isbn = scan.next().trim();
                    while (!Validator.isValidISBN(isbn)) {
                        System.out.println("Ogitltig ISBN! Skriv igen:");
                        isbn = scan.next().trim();
                    }
                    try {book.setIsbn(isbn);System.out.println("ISBN ändrat!");} catch (RuntimeException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 3:
                    System.out.println("Ändra till:"); String yea = scan.next();
                    while (!Validator.isValidYear(yea)) {
                        System.out.println("Ogiltigt år! Skriv igen:");
                        yea = scan.next();
                    }
                    int year = Integer.parseInt(yea);
                    book.setYearPublished(year);
                    break;
                case 0: System.out.println("Går tillbaka...");
                active = false; loggedInAdminMenu(true);
            }
        }
    }

    public static void categoryMenu(boolean status) throws SQLException {

        while (status) {
            System.out.println("===Kategorimeny===");
            System.out.println("1-Lägg till en kategori");
            System.out.println("2-Radera en kategori");
            System.out.println("3-Lägg till kategori för en produkt"); // Vill jag verkligen göra detta
            System.out.println("0-Gå tillbaka");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();
            ArrayList<String> list = new ArrayList<>();
            String categ = "";
            String descrip = "";

            switch (choice) {
                case 1: // adding a category
                    try {list = BookService.categoryList();} catch (SQLException e) {
                        System.out.println("Metodfel: " + e.getMessage());}
                    System.out.println("Existerande kategorier:");
                    for (String cat : list) {
                        System.out.println("-" + cat);
                    }
                    System.out.println("Skriv kategorin du vill lägga till:"); categ = scan.next().trim();
                    System.out.println("Skriv till en beskrivning till kategorin:"); descrip = scan.next().trim();

                    try {BookService.addCategory(categ, descrip);} catch (SQLException e) {
                        System.out.println("Metodfel: " + e.getMessage());}
                    break;
                case 2: // removing a category
                    try {list = BookService.categoryList();} catch (SQLException e) {
                        System.out.println("Metodfel: " + e.getMessage());}
                    System.out.println("Existerande kategorier:");
                    for (String cat : list) {
                        System.out.println("-" + cat);
                    }
                    System.out.println("Skriv kategorin du vill ta bort:");categ = scan.next().trim();
                    try {BookService.removeCategory(categ);} catch (SQLException e) {System.out.println("Metodfel: "+e.getMessage());}

                    break;
                case 3: try {BookService.changeCategory();} catch (SQLException e) {throw new RuntimeException(e);}
                    break;
                case 0: System.out.println("Går tillbaka...");
                status = false; loggedInAdminMenu(true);
            }
        }
    }

    public static void adminFineMenu(boolean active) throws SQLException {

        while (active) {

            System.out.println("===Böter meny[Admin]===");
            System.out.println("1. Se alla aktiva böter");
            System.out.println("2. Ta bort en aktiv bot");
            System.out.println("0. Gå tillbaka");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1:  // see every active fine
                    try {FineService.allActiveFines();} catch (RuntimeException e) {
                    throw new RuntimeException(e);
                }
                break;
                case 2: // remove a fine from active fines
                    try {FineService.removeFine();} catch (RuntimeException e) {
                    throw new RuntimeException(e);
                }
                    break;
                case 0: System.out.println("Går tillbaka...");
                active = false; loggedInAdminMenu(true);
            }
        }
    }
}
