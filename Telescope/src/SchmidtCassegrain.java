public class SchmidtCassegrain extends Catadioptric{
    public SchmidtCassegrain(int focalLength, double aperture, String brand, String model,
               String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Schmidt-Cassegrain telescope with front corrector lens and spherical mirrors";
    }
}
