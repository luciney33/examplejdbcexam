package org.example.ui;

import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import org.example.domain.error.AppError;
import org.example.domain.service.FactionService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main0_1 {
    public static void main(String[] args) {
        try {
            SeContainerInitializer initializer = SeContainerInitializer.newInstance();
            SeContainer container = initializer.initialize();
            FactionService factionService = container.select(FactionService.class).get();

            factionService.importXmlData();
            factionService.executeCousinTest();
    }catch (Exception e){
        throw new AppError(e.getMessage());
        }
    }
}