public class Newtonian extends Reflector{
    public Newtonian(int focalLength, double aperture, String brand,
                     String model, String serialNumber, char challengeRating) {
        super(focalLength, aperture, brand, model, serialNumber, challengeRating);
        this.description = "Newtonian reflector telescope with a parabolic mirror and side eyepiece";
    }
}
