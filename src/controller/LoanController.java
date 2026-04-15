package controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class LoanController {

    public void bookMenu(boolean active) {

        Scanner scan = new Scanner(System.in);
        while(active) {
            System.out.println("===Bokmenyn===");
            System.out.println("1. Sök efter en bok");
            System.out.println("2. Låna en bok");
            System.out.println("3. Lämna tillbaka en bok");
            System.out.println("0. Gå tillbaka");
            System.out.println("Välj:");

            int choice = scan.nextInt();

            switch (choice) {
                case 1:
            }
        }
    }
}
