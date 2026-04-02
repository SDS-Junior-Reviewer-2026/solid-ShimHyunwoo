package vehicle;

public class Vehicle {

    private final int maxFuel; // 최대
    private int remainingFuel; // 현재

    public Vehicle(final int maxFuel) {
        this.maxFuel = maxFuel;
        remainingFuel = maxFuel; // 초기는 최대로 연료 세팅
    }

    public void receiveFuel(final int amount) {
        remainingFuel = Math.min(remainingFuel + amount, maxFuel);
    }

    public int getMaxFuel() {
        return maxFuel;
    }

    public int getRemainingFuel() {
        return remainingFuel;
    }

    public void accelerate() {
        if (remainingFuel > 0) {
            remainingFuel--;
        }
    }

}
