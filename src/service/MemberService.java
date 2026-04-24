package service;

import controller.AdminController;
import controller.MemberController;
import dto.LoanDTO;
import model.Admin;
import model.Member;
import dto.MemberDTO;
import repository.AdminRepo;
import repository.LoanRepo;
import repository.MemberRepo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MemberService {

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
                    System.out.println("Fortsätter...");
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
            System.out.println("Skriv ditt förnamn:");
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

    public static Boolean validateCreate(boolean active) throws SQLException {

        while (active) {


            System.out.println("Laddar...");
            boolean active1 = true;
            String valid1 = enterFirst(active1);
            while (valid1 == null) {
                valid1 = enterEmail(active1);
            }
            // only when it returns false is when you get to continue
            boolean active2 = true;
            String valid2 = enterLast(active2); // runs second
            while (valid2 == null) { // means it didn't work
                valid2 = enterLast(active2); // otherwise this is skipped
            } // run again
            boolean active3 = true;
            String valid3 = enterEmail(active3);
            while (valid3 == null) {
                valid3 = enterEmail(active3);
            }
            boolean active4 = true;
            String valid4 = enterPassword(active4);
            while (valid4 == null) {
                valid4 = enterEmail(active3);
            }

            boolean state = MemberRepo.createMember(valid1,valid2,valid3,valid4);
            if(state) {
                System.out.println("Välkommen ny användare! Du kan logga in nu. Återvänder...");
                return true;}
            else {System.out.print("Återvänder till gästmenyn...");}
        }
        return false; // unfinished
    }

    public static Member validateLogin(boolean active) throws SQLException {

        while (active) {

            System.out.println("Laddar...");
            boolean active1 = true;
            String valid1 = enterEmail(active1);
            while (!Validator.isValidEmail(valid1)) {
                valid1 = enterEmail(active1);
            }

            System.out.println("Skickar "+valid1+" till databasen");
            Member e = MemberRepo.verifyMemberEmail(valid1); // passing the value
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
            Member p = MemberRepo.verifyMemberPass(valid1,valid2);

            int choice; // just if
            // check if the values you inputted get the same object...
            if (p != null) { // objects need to be from the same admin
                System.out.println("Giltigt! Loggar in...");
               active = false; return p;// login has been validated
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



   //meant for admin use
    public static void showAllMembers() {
        System.out.println("Hämtar...");
        try {
            ArrayList<MemberDTO> members = MemberRepo.getActiveMembers();
            if (members != null) { for(MemberDTO member : members) {
            System.out.println("Användare:"+member.getFirstName()+" "+member.getLastName()+" - "+member.getEmail()+" ["+member.getMembershipType()+"]");}}
            else {System.out.println("Finns ej aktiva användare");}
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    // meant for admin use
    public static void removeActiveMember() {
        System.out.println("Hämtar...");
        try {
            ArrayList<MemberDTO> members = MemberRepo.getActiveMembers();
            for (MemberDTO member : members) {
                System.out.println("Användare:"+member.getFirstName()+" "+member.getLastName()+" - "+member.getEmail()+" ["+member.getMembershipType()+"]");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Vem vill du ta bort?");
        System.out.println("email:");
        String mem = scan.next().trim();
        try {
            MemberRepo.removeActiveMember(mem);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void checkSelf(boolean active, String id) throws SQLException {

        while (active) {
            System.out.println("Hämtar...");
            int e = Integer.parseInt(id);
            Member m = MemberRepo.checkMember(e);
            if (m != null) { // means it returned something real
                System.out.println("Dina detaljer:");
                System.out.println("Medlem:"+m.getId()+" - " + m.getFirstName() + " " + m.getLastName());
                System.out.println("Medlem sedan - "+m.getMembershipDate()+" - Typ " + m.getMembershipType());
                System.out.println("Email: "+m.getEmail()+" | Lösenord:"+m.getPassword()+" | Status:"+m.getStatus());
                active = false; MemberController.standardUserMenu(true);
            } else {
                System.out.println("Nåt gick fel! Går tillbaka...");
                active = false; MemberController.standardUserMenu(true);
            }
        }
    }
    public static void changeSelf(boolean active, String id) throws SQLException {

        while (active) {
            System.out.println("Hämtar...");
            int i = Integer.parseInt(id);
            Member m = MemberRepo.checkMember(i);
            if (m != null) { // means it returned something real
                System.out.println("Dina detaljer:");
                System.out.println("Medlem:"+m.getId()+" - " + m.getFirstName() + " " + m.getLastName());
                System.out.println("Medlem sedan - "+m.getMembershipDate()+" - Typ " + m.getMembershipType());
                System.out.println("Email: "+m.getEmail()+" | Lösenord:"+m.getPassword()+" | Status:"+m.getStatus());

                System.out.println("Vad vill du ändra");
                System.out.println(">");
                System.out.println("1. Mitt namn");
                System.out.println("2. Emailet");
                System.out.println("3. Medlemskapstyp");
                System.out.println("4. lösenordet");
                System.out.println("5. Din status");
                System.out.println("6. Avsluta");
                System.out.println("Välj:");

                int choice = scan.nextInt();
                switch (choice) {
                    case 1: System.out.println("Ny förnamn:"); String n = scan.next().trim();
                    System.out.println("Ny efternamn:"); String e = scan.next().trim();
                    if (Validator.isValidName(n) && Validator.isValidName(e)) {MemberRepo.changeMemberName(i,n,e);}
                    else {System.out.print("Ej går...");}
                    break;

                    case 2: System.out.println("Ny email:"); String a = scan.next().trim();
                    if (Validator.isValidEmail(a)) {MemberRepo.changeMemberEmail(i,a);}
                    else {System.out.print("Ej går...");}
                    break;

                    case 3: System.out.println("Skriv vilket medlemskap du vill ha:"); String t = scan.next().trim();
                    if (t.equals("standard") || t.equals("premium")) {MemberRepo.changeMemberType(i,t);}
                    else {System.out.print("Felaktig typ");}
                    break;

                    case 4: System.out.println("Skriv ditt nya lösenord:"); String f1 = scan.next().trim();
                        System.out.println("Skriv igen för att bekräfta:"); String f2 = scan.next().trim();
                        if (f1.equals(f2)) {
                            if (Validator.isValidPass(f2)) {MemberRepo.changeMemberPass(i,f2);}
                            else {System.out.println("Ej går...");}
                        } else {System.out.println("Ej samma...");}
                        break;
                    case 5: System.out.println("Skriv ditt nya status:"); String s = scan.next().trim();
                    if (s.equals("active")||s.equals("suspended")||s.equals("expired")) {MemberRepo.changeMemberStatus(i,s);}
                    else {System.out.println("Ej går...");}
                    break;
                    case 6: active = false; MemberController.standardUserMenu(true);
                    default: System.out.println("Ogiltig input...");
                }

            }
            else {
                System.out.println("Nåt gick fel! Går tillbaka...");
                active = false; MemberController.standardUserMenu(true);
            }
        }
    }

}


