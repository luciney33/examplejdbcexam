package org.example.ui;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import org.example.domain.model.BattleDTO;
import org.example.domain.model.FactionDTO;
import org.example.domain.service.BattleService;

import java.time.LocalDate;
import java.util.Scanner;

public class mainEx3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SeContainerInitializer initializer = SeContainerInitializer.newInstance();
        SeContainer container = initializer.initialize();
        BattleService battleService = container.select(BattleService.class).get();
        try {
            System.out.println("Enter reader name:");
            String name = sc.nextLine().trim();

            String nameF1;
            BattleDTO batlle = null;
            do {
                System.out.println("Enter name:");
                try {
                    nameF1 = sc.nextLine().trim();
                    String nameFoneFinal = nameF1;;
                    batlle = battleService.getAll().stream()
                            .filter(f -> f.getFaction_one().equalsIgnoreCase(nameFoneFinal))
                            .findFirst()
                            .orElse(null);

                    if (batlle == null) {
                        System.out.println("Invalid type name. Try again");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a valid name");
                }
            } while (batlle == null);




            System.out.println("Enter place name:");
            String placeName = sc.nextLine().trim();

            LocalDate date;
            while (true) {
                System.out.println("Enter birth date (YYYY-MM-DD):");
                String birthDateStr = sc.nextLine().trim();
                try {
                    date = LocalDate.parse(birthDateStr);
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid date format. Use YYYY-MM-DD.");
                }
            }

            int spy;
            while (true) {
                System.out.println("Enter spy ID:");
                try {
                    spy = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid ID. Please enter a numeric ID.");
                }
            }

            BattleDTO battleDTO = new BattleDTO(0, name, , null, placeName, date, spy);


            BattleDTO saved = battleService.add(battleDTO, factionDTO1);
            if (saved != null) {
                System.out.println("Reader created with ID " + saved.getIdReader());
            } else {
                System.out.println("Reader not created.");
            }
            return saved;
        } catch (DataBaseError e) {
            System.err.println("Database error: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Error creating reader: " + e.getMessage());
            return null;
        }
    }
}
