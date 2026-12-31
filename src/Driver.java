public class Driver extends Person {
    private String license;

    public Driver(String name, String license) {
        super(name);
        this.license = license;
    }

    public void introduce() {
        System.out.println("Name: " + getName() + ", license: " + license);
    }
}
