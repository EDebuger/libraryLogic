package controller;

import service.AdminService.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class AdminController {

    //menu
    public static void adminMenu(boolean active) {

        while (active) {
            System.out.println("===Admin meny===");
            System.out.println("1. Logga in");
            System.out.println("0. Gå tillbaka");
            System.out.println("Välj:");

            Scanner scan = new Scanner(System.in);
            int choice = scan.nextInt();

            switch (choice) {
                case 1: class loggingIn = LoggingIn;
            }
        }
    }
}
