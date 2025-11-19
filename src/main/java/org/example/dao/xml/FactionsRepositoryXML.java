package org.example.dao.xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.example.common.Configuration;
import org.example.dao.xml.model.FactionEntityXML;
import org.example.dao.xml.model.FactionsEntityXML;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

public class FactionsRepositoryXML {
    public List<FactionEntityXML> getAll() {
        try {
            JAXBContext context = JAXBContext.newInstance(FactionsEntityXML.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            Path xmlFile = Paths.get(Configuration.getInstance().getProperty("xmlFactionsFile"));
            if (!Files.exists(xmlFile)) {
                return Collections.emptyList();
            }

            // con try-with-resources cierra automáticamente el InputStream
            try (InputStream is = Files.newInputStream(xmlFile)) {
                FactionsEntityXML factionsWrapper = (FactionsEntityXML) unmarshaller.unmarshal(is);

                if (factionsWrapper == null) {
                    return Collections.emptyList();
                }
                if (factionsWrapper.getFactions() == null) {
                    return Collections.emptyList();
                }

                return factionsWrapper.getFactions();
            }


        } catch (JAXBException | IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al leer lectores desde XML", e);
        }
    }
}
