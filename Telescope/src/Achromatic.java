public class Achromatic extends Refractor {
    public Achromatic(int focalLength, double aperture, String brand,
                     String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Achromatic Refractor (Doublet Lens)";
    }
}
