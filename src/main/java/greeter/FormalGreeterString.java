package greeter;

public class FormalGreeterString implements GreeterString {

    @Override
    public String greet() {
        return "Good evening, sir.";
    }

}