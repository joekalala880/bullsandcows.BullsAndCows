package bullsandcows;

import java.util.ArrayList;

/**
 *
 * @author kalalajoel
 */
public class Cow extends Animal {

    private ArrayList<LoctationRecord> lacRecs;

    public Cow(String registrationNumber, String sireRegNum, String damRegNum,
            char gender, int month, int day, int year, String name,
            ClassificationScore classificationScore,
            ArrayList<LoctationRecord> lacRecs) {

        super(registrationNumber, sireRegNum, damRegNum, gender,
                month, day, year, name, classificationScore);

        this.lacRecs = lacRecs;
    }

    @Override
 public String toString() {
    String str = super.toString();

    if (lacRecs == null || lacRecs.isEmpty()) {
        str += "No Milk Records\n";
    } else {
        str += "Milk Records\n";
        for (LoctationRecord rec : lacRecs) {
            str += rec + "\n";
        }
    }

    return str;
}
}