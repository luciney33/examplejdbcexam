package org.example.dao.xml.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "factions")
@XmlAccessorType(XmlAccessType.FIELD)
public class FactionsEntityXML {
    @XmlElement(name = "faction")
    private List<FactionEntityXML> factions = new ArrayList<>();

    public FactionsEntityXML() {
    }

    public List<FactionEntityXML> getFactions() {
        return factions;
    }

    public void setFactions(List<FactionEntityXML> factions) {
        this.factions = factions;
    }
    @Override
    public String toString() {
        return factions.toString();
    }
}
