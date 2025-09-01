public abstract class Reflector extends Telescope{
    public Reflector(int focalLength, double aperture, String brand,
                        String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "A reflector telescope";
    }
}
