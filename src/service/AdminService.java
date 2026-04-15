package service;

import java.util.Scanner;
import service.Validator.*;
import repository.AdminRepo.*;

public class AdminService {


    static Scanner scan = new Scanner(System.in);

    public static String enterEmail(boolean subStatus) {

        while (subStatus) {
            System.out.println("Skriv ditt mail");
            String pass = scan.next().toString().trim(); int num = 0;

            if (pass.isEmpty()) {System.out.println("Skriv in något!");}
            else {return pass;}
        }
        return null;
    }
    public static String enterPassword(boolean subStatus) {

        while (subStatus) {
            System.out.println("Skriv ditt lösenord");
            String email = scan.next().toString().trim(); int num = 0;

            if (email.isEmpty()) {num = 1;}
            else if (!Validator.isValidEmail(email)) {num = 2;} // if condition not met
            else if (Validator.isValidEmail(email)) {num = 3;}  // if met

            switch (num) {
                case 1: System.out.println("Inget skrevs");
                    break;
                case 2: System.out.println("Inget mejl skrevs");
                    break;
                case 3: // accepted
                    System.out.println("...Accepterat mejlet");
                    return email; // no break so it ends
                default:
                    System.out.println("Märkligt input...");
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


                System.out.println("Loading...");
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

}
