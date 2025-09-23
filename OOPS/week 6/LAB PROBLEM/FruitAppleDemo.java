class Fruit {
    protected String color;
    protected String taste;

    Fruit(String color, String taste) {
        this.color = color;
        this.taste = taste;
    }

    void showFruitInfo() {
        System.out.println("Fruit Color: " + color);
        System.out.println("Fruit Taste: " + taste);
    }
}

class Apple extends Fruit {
    private String variety;

    Apple(String color, String taste, String variety) {
        super(color, taste);
        this.variety = variety;
    }

    void showAppleInfo() {
        showFruitInfo();
        System.out.println("Apple Variety: " + variety);
    }
}

public class FruitAppleDemo {
    public static void main(String[] args) {
        Apple a1 = new Apple("Red", "Sweet", "Fuji");
        a1.showAppleInfo();
    }
}

