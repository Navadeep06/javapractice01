package classandobject;
class sMobile {
    private String brand;
    private String model;
    private double price;

    public void setBrand(String b) {
        brand = b;
    }

    public void setModel(String m) {
        model = m;
    }

    public void setPrice(double p) {
        price = p;
    }
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }
}

public class mobile{
    public static void main(String[] args) {
        sMobile m = new sMobile();

        m.setBrand("Samsung");
        m.setModel("S24");
        m.setPrice(75000);

        System.out.println(m.getBrand());
        System.out.println(m.getModel());
        System.out.println(m.getPrice());
    }
}