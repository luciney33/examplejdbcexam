package org.example.dao.xml.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "weapon")
@XmlAccessorType(XmlAccessType.FIELD)
public class WeaponEntityXML {
    @XmlElement(name = "name")
    private String wName;

    @XmlElement(name = "price") // Corregido a "price"
    private Double wPrice;

    public WeaponEntityXML(){}

    public String getwName() {
        return wName;
    }

    public void setwName(String wName) {
        this.wName = wName;
    }

    public Double getwPrice() {
        return wPrice;
    }

    public void setwPrice(Double wPrice) {
        this.wPrice = wPrice;
    }
}
