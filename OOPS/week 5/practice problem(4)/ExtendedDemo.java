// Single file containing both classes

// AccessModifierDemo is package-private (no public keyword)
class AccessModifierDemo {
    private int privateField;
    String defaultField;             // package-private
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
}

// This is the single public class (filename must match this)
public class ExtendedDemo extends AccessModifierDemo {

    public ExtendedDemo(int privateField,
                        String defaultField,
                        double protectedField,
                        boolean publicField) {
        super(privateField, defaultField, protectedField, publicField);
    }

    public void testInheritedAccess() {
        // protected & public members are accessible in a subclass
        System.out.println(protectedField);
        System.out.println(publicField);

        protectedMethod();
        publicMethod();
    }

    @Override
    protected void protectedMethod() {
        System.out.println("Overridden protected method in ExtendedDemo");
    }

    public static void main(String[] args) {
        // Demonstrate subclass access
        ExtendedDemo child = new ExtendedDemo(40, "Ext", 2.71, false);
        child.testInheritedAccess();

        // Demonstrate normal usage
        AccessModifierDemo parent =
            new AccessModifierDemo(50, "Parent", 1.61, true);
        parent.publicMethod();

        // Simulate what PackageTestMain did
        AccessModifierDemo demo =
            new AccessModifierDemo(30, "CrossPkg", 9.81, true);
        System.out.println(demo.publicField);
        demo.publicMethod();
    }
}
