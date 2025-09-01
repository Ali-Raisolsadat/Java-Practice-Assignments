public class RoweAckermannSchmidtAstrograph extends Catadioptric{
    public RoweAckermannSchmidtAstrograph(int focalLength, double aperture, String brand, String model,
                String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "RASA (Rowe-Ackermann Schmidt Astrograph) designed exclusively for astrophotography";
    }
}
