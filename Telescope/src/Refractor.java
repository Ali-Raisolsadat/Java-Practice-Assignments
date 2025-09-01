public abstract class Refractor extends Telescope{
    public Refractor(int focalLength, double aperture, String brand,
                     String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "A refractor telescope";
    }
}
