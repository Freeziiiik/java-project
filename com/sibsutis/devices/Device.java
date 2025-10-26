package com.sibsutis.devices;
import com.sibsutis.Printable;


public abstract class Device implements Printable {
    private int id;
    private int price;
    private String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    public int Getid(){
        return id;
    }
    public int Getprice(){
        return price;
    }
    public String Getip(){
        return ip;
    }

    @Override
    public String print(){
        return ("device: id: " + id + "price: " + price + "ip: " + ip);
    }

    public abstract String getDeviceType();
}