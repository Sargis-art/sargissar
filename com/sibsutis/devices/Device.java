package com.sibsutis.devices;

import com.sibsutis.Printable;
import java.util.Objects;

// Абстрактный класс Device с реализацией Printable
public abstract class Device implements Printable {
    private int id;
    private int price;
    private String ip; // Может быть null

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    @Override
    public String print() {
        return "ID: " + id + ", Price: " + price + ", IP: " + ip + ", Type: " + getDeviceType();
    }

    // Абстрактный метод для типа устройства
    public abstract String getDeviceType();

    // Реализация equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device = (Device) o;
        return id == device.id &&
               price == device.price &&
               Objects.equals(ip, device.ip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, price, ip);
    }
}

