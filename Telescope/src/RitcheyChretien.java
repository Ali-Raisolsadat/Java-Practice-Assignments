public class RitcheyChretien extends Catadioptric{
    public RitcheyChretien(int focalLength, double aperture, String brand, String model,
               String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Ritchey–Chrétien telescope with hyperbolic mirrors for wide-angle clarity";
    }
}
