import java.util.ArrayList;

public abstract class Telescope implements Comparable<Telescope>{
    private int focalLength;
    private double aperture;
    private String brand;
    private String model;
    private String serialNumber;
    private char challengeRating;
    private ArrayList<String> notes;

    protected String description = "A telescope";

    public Telescope(int focalLength, double aperture, String brand,
                     String model, String serialNumber, char challengeRating) {
        this.focalLength = focalLength;
        this.aperture = aperture;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.challengeRating = challengeRating;
        this.notes = new ArrayList<>();
    }

    public int getFocalLength() {
        return focalLength;
    }

    public double getAperture() {
        return aperture;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public char getChallengeRating() {
        return challengeRating;
    }

    public double getFocalRatio() {
        double ratio = (double) focalLength / aperture;
        return Math.round(ratio * 10.0) / 10.0;
    }

    /**
     * Accessor for the brand and model of the telescope. This method
     * returns both the manufacturer and model identification name as
     * one whole string.
     * @return the brand and the model name
     */
    public String getBrandAndModel(){
        return getBrand() + " " + getModel();
    }


    public int getMagnification(double eyepieceFocalLength) {
        return (int) (focalLength / eyepieceFocalLength);
    }

    public void addNote(String note) {
        notes.add(note);
    }

    public boolean hasNotes() {
        return !notes.isEmpty();
    }


    public ArrayList<String> getNotes() {
        return new ArrayList<>(notes);
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append(description).append("\n");
        sb.append("\tof focal length: ").append(focalLength).append("\n");
        sb.append("\tand aperture: ").append(aperture).append(" mm\n");
        sb.append("\twith focal ratio: f/").append(getFocalRatio()).append("\n");
        sb.append("\tmanufactured by: ").append(brand).append("\n");
        sb.append("\thaving serial number: ").append(serialNumber).append("\n");
        String rating = (challengeRating == 'B') ? "Beginner" : (challengeRating == 'I') ? "Intermediate" : "Advanced";
        sb.append("\tChallenge Level: ").append(rating).append("\n");

        if (hasNotes()) {
            sb.append("\tNotes:\n");
            for (String note : notes)
                sb.append("\t\t").append(note).append("\n");
        }

        return sb.toString();
    }

    @Override
    public int compareTo(Telescope o) {
        return Double.compare(this.getFocalRatio(), o.getFocalRatio());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Telescope)) return false;
        Telescope other = (Telescope) o;
        return Math.abs(this.getFocalRatio() - other.getFocalRatio()) < 0.0001;
    }
}
