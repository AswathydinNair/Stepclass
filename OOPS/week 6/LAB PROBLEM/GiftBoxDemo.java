class Box {
    void pack() {
        System.out.println("Box is being packed.");
    }

    void unpack() {
        System.out.println("Box is being unpacked.");
    }
}

class GiftBox extends Box {
    @Override
    void pack() {
        super.pack();
        System.out.println("GiftBox is decorated with wrapping paper and ribbon.");
    }

    @Override
    void unpack() {
        super.unpack();
        System.out.println("GiftBox reveals a surprise gift inside!");
    }
}

public class GiftBoxDemo {
    public static void main(String[] args) {
        GiftBox g1 = new GiftBox();
        g1.pack();
        g1.unpack();
    }
}

