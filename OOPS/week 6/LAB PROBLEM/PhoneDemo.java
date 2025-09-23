class Phone {
    protected String brand;
    protected String model;

    Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        System.out.println("Phone constructor called: " + brand + " " + model);
    }
}

class SmartPhone extends Phone {
    private String operatingSystem;

    SmartPhone(String brand, String model, String os) {
        super(brand, model);
        this.operatingSystem = os;
        System.out.println("SmartPhone constructor called: " + operatingSystem);
    }
}

public class PhoneDemo {
    public static void main(String[] args) {
        SmartPhone s1 = new SmartPhone("Samsung", "Galaxy S22", "Android");
        SmartPhone s2 = new SmartPhone("Apple", "iPhone 14", "iOS");
    }
}

