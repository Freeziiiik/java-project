package com.sibsutis.devices;
import java.util.Objects;

public class Phone extends Device {

    public Phone(int id, int price, int unused){
        super(id, price, null);
    }

    public Phone(int id, int price, int unused, String ip){
        super(id, price, ip);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Phone that = (Phone) obj;
        return Getid() == that.Getid() && Getprice() == that.Getprice() && Objects.equals(Getip(), that.Getip());
    }

    @Override
    public int hashCode() {
        return Objects.hash(Getid(), Getprice(), Getip());
    }

}