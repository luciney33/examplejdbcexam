package org.example.ui;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import org.example.domain.error.DataBaseError;
import org.example.domain.model.WeaponsDTO;
import org.example.domain.service.WeaponService;

import java.util.List;
import java.util.Scanner;

public class mainEx2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SeContainerInitializer initializer = SeContainerInitializer.newInstance();
        SeContainer container = initializer.initialize();
        WeaponService weaponService = container.select(WeaponService.class).get();

        List<WeaponsDTO> lista = weaponService.getAll();
        if (lista.isEmpty()) {
            System.out.println("No readers to delete");
            return;
        }

        int id = -1;
        boolean exists = false;
        do {
            System.out.println("Enter the ID of the reader you want to delete:");
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid reader ID.");
            }

            int finalId = id;
            exists = lista.stream().anyMatch(w -> w.getId() == finalId);
            if (!exists) {
                System.out.println("Reader with ID " + id + " does not exist. Try again.");
            }
        } while (!exists);

            WeaponsDTO weaponsDTO = new WeaponsDTO(id,null,0.0);
        try {
            weaponService.delete(weaponsDTO);
        } catch (DataBaseError e) {
            System.out.println("Cannot delete the reader due to existing dependencies.");
        }
    }
}
