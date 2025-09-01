public abstract class Catadioptric extends Telescope{
    public Catadioptric(int focalLength, double aperture, String brand,
                        String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "A refractor telescope";
    }
}
