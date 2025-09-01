public class MaksutovCassegrain extends Catadioptric{
    public MaksutovCassegrain(int focalLength, double aperture, String brand, String model,
                              String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Maksutov-Cassegrain telescope with front spherical corrector and silver spot mirror";
    }
}
