package greeter;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class GreeterFactory {

    private final Map<Formality, Supplier<GreeterString>> registry = new HashMap<>();

    public GreeterFactory() {
        register(Formality.FORMAL, FormalGreeterString::new);
        register(Formality.CASUAL, CasualGreeterString::new);
        register(Formality.INTIMATE, IntimateGreeterString::new);
        register(Formality.DEFAULT, DefaultGreeterString::new);
    }

    public void register(Formality formality, Supplier<GreeterString> supplier) {
        registry.put(formality, supplier);
    }

    public GreeterString createGreeter(Formality formality) {
        Supplier<GreeterString> supplier = registry.get(formality);
        if (supplier == null) {
            throw new IllegalArgumentException("Unknown formality: " + formality);
        }
        return supplier.get();
    }
}