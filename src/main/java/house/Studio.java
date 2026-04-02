package house;

public class Studio extends Apartment {
    public Studio() {
        this.numberOfBedrooms = 0;
    }

    public void setSquareFootage(int sqft) {
        this.squareFootage = sqft;
    }

    public void upgradeBedroomNumber() {
        // Studio has no bedrooms to upgrade
    }
}