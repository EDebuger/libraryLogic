package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import controller.AdminController;
import dto.BookDTO;
import model.Admin;
import model.Book;
import repository.AdminRepo;
import repository.AuthorRepo;
import repository.BookRepo;
import service.Validator.*;
import repository.AdminRepo.*;

public class AdminService {


    static Scanner scan = new Scanner(System.in);

    public static String enterEmail(boolean subStatus) {
        System.out.println("Skriv ditt email:");

        while (subStatus) {

            String email = scan.next().toString().trim(); int num = 0;

            if (email.isEmpty()) {num = 1;}
            else if (!Validator.isValidEmail(email)) {num = 2;}
            else if (Validator.isValidEmail(email)) {num = 3;}

            switch (num) {
                case 1: System.out.println("Skriv ditt email:");
                break;
                case 2: System.out.println("Inte ett passande email!");
                 System.out.println("Skriv igen:!");
                break;
                case 3: System.out.println("Accepterat emajlet!");
                 System.out.println("Fortsätter...");
                return email;
                default: System.out.println("Märkligt input...");
            }
        }
        return null;
    }
    public static String enterPassword(boolean subStatus) {

            System.out.println("Skriv ditt lösenord");
        while (subStatus) {
            String pass = scan.next().toString().trim(); int num = 0;

            if (pass.isEmpty()) {num = 1;}
            else if (!Validator.isValidPass(pass)) {num = 2;} // if condition not met
            else if (Validator.isValidPass(pass)) {num = 3;}  // if met

            switch (num) {
                case 1: System.out.println("Inget skrevs");
                    break;
                case 2: System.out.println("Inga mellanslag och högst 12 bokstäver!");
                    break;
                case 3: // accepted
                    System.out.println("...Accepterat lösenordet");
                    return pass; // no break so it ends
                default: System.out.println("Märkligt input...");
            }
            // continue loop until valid or change subStatus externally
        }
        return null;
    }


    // this class handles input for account creation


        // adds layers of chekcs
        static String enterFirst(boolean subStatus) {

            while (subStatus) {
                //each if runs, have to pass each one
                System.out.println("Skriv ditt föramn:");
                String firstName = scan.next().toString().trim(); int num = 0; // decides which happens
                //checks it's not empty | checks it's valid
                if (firstName.isEmpty()) {num = 1;}
                else if (!Validator.isValidName(firstName)) {num = 2;}
                else if (Validator.isValidName(firstName)) {num = 3;}
                switch (num) {
                    case 1: System.out.println("Inget skrevs");
                    break;
                    case 2: System.out.println("Inte lämpligt, skriv bara bokstäver och högst 15");
                    break;
                    case 3: System.out.println("...Accepterat förnamnet");
                        return firstName;

                    default: System.out.println("Märkligt input...");
                    break;
                }
            }
            return null;
        }

        public static String enterLast(boolean subStatus) {

            while (subStatus) {
                //each if runs, have to pass each one
                System.out.println("Skriv ditt efternamn:");
                String lastName = scan.next().toString().trim(); int num = 0;

                if(lastName.isEmpty()){num = 1;}
                else if(!Validator.isValidName(lastName)){num = 2;}
                else if(Validator.isValidName(lastName)){num = 3;}

                switch (num) {
                    //checks it's not empty | checks it's valid
                    case 1:
                        System.out.println("Inget skrevs");
                    break; // break snaps you back to the beginning of the loop
                    case 2:
                        System.out.println("Inte lämpligt, skriv bara bokstäver och högst 15");
                    break;
                    case 3:
                        System.out.println("...Accepterat efternamnet");
                        return lastName; // the name typed goes out

                    default: System.out.println("Märkligt input");
                }
            } return null;
        }

        public static Boolean validateCreate(boolean active) {

            while (active) {


                System.out.println("Laddar...");
                boolean active1 = true;
                String valid1 = enterFirst(active1);
                if (valid1 == null) {
                    enterEmail(active1);
                }
                // only when it returns false is when you get to continue
                boolean active2 = true;
                String valid2 = enterLast(active2); // runs second
                if (valid2 == null) { // means it didn't work
                    enterLast(active2); // otherwise this is skipped
                } // run again
                boolean active3 = true;
                String valid3 = enterEmail(active3);
                if (valid3 == null) {
                    enterEmail(active3);
                }

            }
            return null; // unfinished
        }

        public static Admin validateLogin(boolean active) throws SQLException {

            while (active) {

                System.out.println("Laddar...");
                boolean active1 = true;
                String valid1 = enterEmail(active1);
                while (!Validator.isValidEmail(valid1)) {
                   valid1 = enterEmail(active1);
                }

                System.out.println("Skickar "+valid1+" till databasen");
                Admin e = AdminRepo.verifyAdminEmail(valid1); // passing the value
                if (e == null) {
                    System.out.println("emajlet är ej registrerad");
                    validateLogin(true); // starts over again
                } // user does not advance unless passing this checkpoint

                // only when it returns false is when you get to continue
                boolean active2 = true;
                String valid2 = enterPassword(active2);
                while (!Validator.isValidPass(valid2)) {// keep repeating unless a valid value returns
                    System.out.println("Ovaliderat! Kör om...");
                    valid2 = enterPassword(active2);
                    }

                System.out.println("Skickar "+valid2+" till databasen");
                Admin p = AdminRepo.verifyAdminPass(valid1,valid2);

                int choice; // just if
                // check if the values you inputted get the same object...
                if (p != null) { // objects need to be from the same admin
                    System.out.println("Giltigt! Loggar in...");
                    return p;// login has been validated
                }
                else {
                    System.out.println("Fel lösenord, försök igen?");
                    System.out.println("1-Ja");
                    System.out.println("2-Nej");
                    choice = scan.nextInt();

                    switch (choice) {
                        case 1: validateLogin(true); // start over
                            break;
                        case 2: active = false; return null; // method is over | login failed

                        default: System.out.println("Oacceptabel input, utgår..."); active = false; // exiting anyway
                    }
                }
        }
            return null; // unfinished
    }

    public static void getActiveAdmins(boolean active) throws SQLException {
        System.out.println("Hämtar...");

        ArrayList<Admin> admins = new ArrayList<>();
        while (active) {
            try {admins = AdminRepo.getAllRegularAdmins();}
            catch (SQLException e) {System.out.println("Fel:"+e.getMessage());}

            if(admins != null) { // checkpoint
                for (Admin a : admins) {
                    System.out.println("--- "+a.getFirstName()+" "+a.getLastName()+", "+a.getEmail());}
                active = false; // go out
                AdminController.manageAdminsMenu(true);// go back
            } // outputs everything
            else {System.out.println("Fick inget tillbaka! Går tillbaka...");
            active = false; AdminController.manageAdminsMenu(true);
            }
        }
    }

    public static void searchAdmin(boolean active) throws SQLException {

        while (active) {
            System.out.println("Skriv in fulla namnet");
            System.out.println("Förnamn:");String first = scan.next().trim();
            System.out.println("Efternamn:");String last = scan.next().trim();

            System.out.println("Söker...");
            Admin a = AdminRepo.searchAdmin(first, last);
            if (a != null) { // means it returned something real
                System.out.println("Hittad!");
                System.out.println("--- " + a.getFirstName() + " " + a.getLastName() + ", " + a.getEmail());
                active = false; AdminController.manageAdminsMenu(true);
            } else {
                System.out.println("Ej hittad! Går tillbaka...");
                active = false; AdminController.manageAdminsMenu(true);
            }
        }
    }

    public static void checkSelf(boolean active, String id) throws SQLException {

        while (active) {
            System.out.println("Hämtar...");
            int e = Integer.parseInt(id);
            Admin a = AdminRepo.checkAdmin(e);
            if (a != null) { // means it returned something real
                System.out.println("Dina detaljer:");
                System.out.println("Admin:"+a.getId()+" - " + a.getFirstName() + " " + a.getLastName());
                System.out.println("Email: "+a.getEmail()+" | Lösenord:"+a.getPassword()+" | Typ:"+a.getAdminType());
                active = false; AdminController.loggedInAdminMenu(true);
            } else {
                System.out.println("Nåt gick fel! Går tillbaka...");
                active = false; AdminController.loggedInAdminMenu(true);
            }
        }
    }

    public static void deleteAdmin(boolean active) throws SQLException {

        while (active) {
            System.out.println("Skriv in emailet av adminen du vill ta bort");
            System.out.println("Förnamn:"); String email = scan.next().trim();

            while (!Validator.isValidEmail(email)) {
                System.out.println("Fel insättning, skriv ett passande email");
                email = scan.next().trim();
            }

            System.out.println("Söker...");
            AdminRepo.deleteAdmin(email);

            active = false;
            AdminController.manageAdminsMenu(true);
        }
    }

    public static Book findByTitle(String search) throws SQLException {

            Book book = AdminRepo.searchByTitle(search);
            if (book.getId()>0) {
                System.out.println("Resultat:");
                System.out.println(book.getTitle()+" av "+book.getAuthorName()+" | "+book.getCategory()+": "+"Tillgängliga - "+book.getAvailableCopies());
                return book;
            } else {System.out.println("Inget hittades"); return null; }
        }

        public static void titleChange(int id,String t) throws SQLException {

        AdminRepo.changeTitle(id,t);
        AdminController.adminBookMenu(true);
        }
        public static void isbnChange(int id,String i) throws SQLException {

        AdminRepo.changeIsbn(id,i);
        AdminController.adminBookMenu(true);
        }
        public static void yearChange(int id,int y) throws SQLException {

        AdminRepo.changeYear(id,y);
        AdminController.adminBookMenu(true);
        }
}

