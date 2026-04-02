package vehicle;

public class GasStation {

    public void fillUp(final Vehicle vehicle) {
        int needed = vehicle.getMaxFuel() - vehicle.getRemainingFuel();
        vehicle.receiveFuel(needed);
    }
}
