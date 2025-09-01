public class BirdJones extends Reflector {
    public BirdJones(int focalLength, double aperture, String brand,
                     String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Bird-Jones reflector with spherical mirror and corrective lens in eyepiece tube";
    }
}
