package model;

public class Coche {
    int id;
    String brand;
    String model;
    String color;
    int powerCv;


    public Coche() {
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getPowerCv() {
        return powerCv;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPowerCv(int powerCv) {
        this.powerCv = powerCv;
    }
}
