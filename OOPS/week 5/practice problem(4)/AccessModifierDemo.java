public class AccessModifierDemo {
    private int privateField;
    String defaultField;            // package-private (default)
    protected double protectedField;
    public boolean publicField;

    private void privateMethod() {
        System.out.println("Private method called");
    }
    void defaultMethod() {
        System.out.println("Default method called");
    }
    protected void protectedMethod() {
        System.out.println("Protected method called");
    }
    public void publicMethod() {
        System.out.println("Public method called");
    }

    public AccessModifierDemo(int privateField,
                              String defaultField,
                              double protectedField,
                              boolean publicField) {
        this.privateField = privateField;
        this.defaultField = defaultField;
        this.protectedField = protectedField;
        this.publicField = publicField;
    }

    public void testInternalAccess() {
        System.out.println("Private field: " + privateField);
        System.out.println("Default field: " + defaultField);
        System.out.println("Protected field: " + protectedField);
        System.out.println("Public field: " + publicField);

        privateMethod();
        defaultMethod();
        protectedMethod();
        publicMethod();
    }

    public static void main(String[] args) {
        AccessModifierDemo demo =
            new AccessModifierDemo(10, "Hello", 3.14, true);

        // Accessible members inside the same class
        System.out.println(demo.defaultField);
        System.out.println(demo.protectedField);
        System.out.println(demo.publicField);

        demo.defaultMethod();
        demo.protectedMethod();
        demo.publicMethod();

        demo.testInternalAccess();

        // Call test from the second class in the same package/file
        SamePackageTest.testAccess();
    }
}

// Second class in the same (default) package
class SamePackageTest {
    public static void testAccess() {
        AccessModifierDemo demo =
            new AccessModifierDemo(20, "World", 6.28, false);

        // Accessible because we are in the same package
        System.out.println(demo.defaultField);
        System.out.println(demo.protectedField);
        System.out.println(demo.publicField);

        demo.defaultMethod();
        demo.protectedMethod();
        demo.publicMethod();
    }
}
