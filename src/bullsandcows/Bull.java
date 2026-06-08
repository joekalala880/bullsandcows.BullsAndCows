package bullsandcows;

/**
 *
 * @author kalalajoel
 */
public class Bull extends Animal {

    private Proving proving;

    /**
     * Constructs a new Bull instance.
     */
    public Bull(String registrationNumber, String sireRegNum, String damRegNum,
            char gender, int month, int day, int year, String name,
            ClassificationScore classificationScore, Proving proving) {

        super(registrationNumber, sireRegNum, damRegNum, gender,
                month, day, year, name, classificationScore);

        this.proving = proving;
    }

    @Override
   public String toString() {
    String str = super.toString();

    if (proving == null) {
        str += "Proving: n/a\n";
    } else {
        str += "Proving: " + proving + "\n";
    }

    return str;
}
}