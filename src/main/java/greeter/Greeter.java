package greeter;

public class Greeter {

    private GreeterString greeterString;
    private final GreeterFactory greeterFactory;

    public Greeter(GreeterFactory greeterFactory) {
        this.greeterFactory = greeterFactory;
    }

    public void setGreeterString(GreeterString greeterString) {
        this.greeterString = greeterString;
    }

    public String greet() {
        return greeterString.greet();
    }

}
