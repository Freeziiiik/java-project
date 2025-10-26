package com.sibsutis.devices;
import java.util.Objects;

public class PersonalComputer extends Device {

    public PersonalComputer(int id, int price, int unused) {
        super(id, price, null);
    }

    public PersonalComputer(int id, int price, int unused, String ip) {
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return ("PersonalComputer");
    }

     @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        PersonalComputer that = (PersonalComputer) obj;
        return Getid() == that.Getid() && Getprice() == that.Getprice() && Objects.equals(Getip(), that.Getip());
    }

    @Override
    public int hashCode() {
        return Objects.hash(Getid(), Getprice(), Getip());
    }

}