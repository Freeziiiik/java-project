package com.sibsutis.devices;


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

}