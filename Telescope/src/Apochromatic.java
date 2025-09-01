public class Apochromatic extends Refractor {
    public Apochromatic(int focalLength, double aperture, String brand,
                      String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Apochromatic Refractor (Triplet Lens)";
    }
}