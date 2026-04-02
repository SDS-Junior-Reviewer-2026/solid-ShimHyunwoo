package greeter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GreeterTest {

    private final GreeterFactory factory = new GreeterFactory();

    @Test
    public void testSaysHello() {
        assertEquals("Hello.", factory.createGreeter(Formality.DEFAULT).greet());
    }

    @Test
    public void testSaysHelloFormally() {
        assertEquals("Good evening, sir.", factory.createGreeter(Formality.FORMAL).greet());
    }

    @Test
    public void testSaysHelloCasually() {
        assertEquals("Sup bro?", factory.createGreeter(Formality.CASUAL).greet());
    }

    @Test
    public void testSaysHelloIntimately() {
        assertEquals("Hello Darling!", factory.createGreeter(Formality.INTIMATE).greet());
    }
}