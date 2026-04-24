package service;

import dto.FineDTO;
import model.Fine;
import repository.FineRepo;

import java.util.ArrayList;
import java.util.Scanner;

public class FineService {

    static Scanner scan = new Scanner(System.in);

    // for admin use
    public static void allActiveFines() {
        try {System.out.println("Laddar...");
            ArrayList<Fine> fines = FineRepo.activeFines();
            if (fines != null) {
        for (Fine fine : fines) {System.out.println("Bot:"+fine.getId()+" av lån"+fine.getLoanId()+" | "+fine.getAmount()+"kr | Status:"+fine.getStatus());}
            } else {System.out.println("Inga aktiva böter!");}
        }
        catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public static void removeFine() {
        try {System.out.println("Laddar.."); FineRepo.activeFines();}
        catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Vilken vill du ta bort?");
        System.out.println("Skriv id av boten du vill ta bort:");
        int id = scan.nextInt(); FineRepo.removeFine(id);

    }
    public static void myFines(String id) {
        int i = Integer.parseInt(id);
        try {System.out.println("Hämtar...");
            ArrayList<FineDTO> fines = FineRepo.myFines(i);
            if (fines != null) {
        for (FineDTO fine : fines) {System.out.println("Bot:"+fine.getId()+" av lån "+fine.getTitle()+"("+fine.getLoanId()+") | "+fine.getAmount()+"kr | Status:"+fine.getStatus());}
            } else {System.out.println("Du har inga böter, bra jobbat!");}
        }
        catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
