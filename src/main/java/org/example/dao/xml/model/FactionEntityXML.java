package org.example.dao.xml.model;

import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import org.example.dao.xml.XMLJAXBParsing.LocalDateAdapter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "faction")
@XmlAccessorType(XmlAccessType.FIELD)
public class FactionEntityXML {
    @XmlElement(name = "name")
    private String fName;

    @XmlElement(name = "contact")
    private String contact;

    @XmlElement(name = "planet")
    private String planet;

    @XmlElement(name = "numberCS")
    private int numberControlledSystems;

    @XmlElement(name = "dateLastPurchase")
    @XmlJavaTypeAdapter(value = LocalDateAdapter.class)
    private LocalDate dateLastPurchase;

    @XmlElementWrapper(name = "weapons")
    @XmlElement(name = "weapon")
    private List<WeaponEntityXML> weapons = new ArrayList<>();

    public  FactionEntityXML(){}

    public String getfName() {
        return fName;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPlanet() {
        return planet;
    }

    public void setPlanet(String planet) {
        this.planet = planet;
    }

    public int getNumberControlledSystems() {
        return numberControlledSystems;
    }

    public void setNumberControlledSystems(int numberControlledSystems) {
        this.numberControlledSystems = numberControlledSystems;
    }

    public LocalDate getDateLastPurchase() {
        return dateLastPurchase;
    }

    public void setDateLastPurchase(LocalDate dateLastPurchase) {
        this.dateLastPurchase = dateLastPurchase;
    }

    public List<WeaponEntityXML> getWeapons() {
        return weapons;
    }

    public void setWeapons(List<WeaponEntityXML> weapons) {
        this.weapons = weapons;
    }
}
