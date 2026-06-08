package bullsandcows;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

/**
 * Database of cows. Please complete the documentation
 *
 * @author
 */
public class Database {

    // Declare a Map here do not create it.
    private Map<String, Animal> herd;

    /**
     * Reads the input file and creates either a Bull or Cow object and adds it
     * to the Database NOTE: During development, we print out the full message
     * of the exception by using e.toString() and e.printStackTrace(). That is
     * not recommended for production programs, since it gives hackers too much
     * insight into the innards of the software, possibly allowing them to
     * exploit it.Instead, production programs write error messages to internal
     * log files that hackers wouldn't see.
     *
     * @param fileName a String for the file that we want to use.
     */
 public Database(String fileName) {
    // create your Map here
    herd = new HashMap<>();

    try {
        Scanner inputFile = new Scanner(new File(fileName));

        // TODO put the file reading logic here - look back at baseball!
        String line1 = null;

        while (true) {

            if (line1 == null) {
                if (!inputFile.hasNextLine()) {
                    break;
                }
                line1 = inputFile.nextLine().trim();
            }

            if (line1.length() == 0) {
                line1 = null;
                continue;
            }

            Scanner firstLine = new Scanner(line1);
            String regNum = firstLine.next();
            String sireRegNum = firstLine.next();
            String damRegNum = firstLine.next();
            firstLine.close();

            if (!inputFile.hasNextLine()) {
                break;
            }

            Scanner secondLine = new Scanner(inputFile.nextLine().trim());
            char gender = secondLine.next().charAt(0);
            int month = secondLine.nextInt();
            int day = secondLine.nextInt();
            int year = secondLine.nextInt();
            secondLine.close();

            if (!inputFile.hasNextLine()) {
                break;
            }

            String name = inputFile.nextLine().trim();

            Animal animal;

            if (gender == 'm' || gender == 'M') {
                animal = new Bull(regNum, sireRegNum, damRegNum, gender,
                        month, day, year, name, null, null);
            } else {
                animal = new Cow(regNum, sireRegNum, damRegNum, gender,
                        month, day, year, name, null, null);
            }

            herd.put(regNum, animal);

            line1 = null;

            while (inputFile.hasNextLine()) {
                String possibleNextRecord = inputFile.nextLine().trim();

                if (possibleNextRecord.length() == 0) {
                    continue;
                }

                Scanner checkLine = new Scanner(possibleNextRecord);
                int tokenCount = 0;
                while (checkLine.hasNext()) {
                    checkLine.next();
                    tokenCount++;
                }
                checkLine.close();

              String[] parts = possibleNextRecord.split("\\s+");

if (parts.length == 3
        && parts[0].length() == 10
        && parts[1].length() == 10
        && parts[2].length() == 10) {
    line1 = possibleNextRecord;
    break;

                }
            }
        }

        // comment the next line out when you start on part 5!
        //System.out.println(printHerd());

        inputFile.close();

    } catch (FileNotFoundException ex) {
        System.err.println("File not found.");
        ex.printStackTrace();
        System.exit(1);
    } catch (InputMismatchException ex) {
        System.err.println("Tried to read the wrong data type.");
        ex.printStackTrace();
        System.exit(1);
    } catch (Exception ex) {
        ex.printStackTrace();
        System.exit(1);
    }
}

    /**
     * This method is for debugging the specifications for a B. You should
     * iterate through your map to generate the output String Look at
     * BookStoreMap for an example of iterating over a map.
     *
     * @return a string that is the output of the entire herd if the herd is
     * less that 14 (use with cattle10) for testing.
     */
    public String printHerd() {
        StringBuilder str = new StringBuilder();

        int count = 0;
        for (String key : herd.keySet()) {
            if (count < 10) {
                str.append(herd.get(key)).append("\n");
                count++;
            }
        }

        return str.toString();
    }

    /**
     * Implement this plus countOffspring() and evaluateOffSpring() for an A
     * Method to create a string that represents 2 generations of an animal's
     * ancestry. If the Animal exists in the database, it is printed. If its dam
     * is present it is printed as are the dam's parents if they exist. If its
     * sire is present it is printed as are the sire's parents if they exist.
     *
     * @param regNum the registration number of the animal to evaluate
     * @return a two generation pedigree of the input animal if it exists or a
     * string that says it does not exist.
     */
    public String printPedigree(String regNum) {
        StringBuilder str = new StringBuilder();

        if (!herd.containsKey(regNum)) {
            return "Animal does not exist.";
        }

        Animal animal = herd.get(regNum);
        str.append(animal).append("\n");

        if (herd.containsKey(animal.getSireRegNum())) {
            Animal sire = herd.get(animal.getSireRegNum());
            str.append(sire).append("\n");

            if (herd.containsKey(sire.getSireRegNum())) {
                str.append(herd.get(sire.getSireRegNum())).append("\n");
            }

            if (herd.containsKey(sire.getDamRegNum())) {
                str.append(herd.get(sire.getDamRegNum())).append("\n");
            }
        }

        if (herd.containsKey(animal.getDamRegNum())) {
            Animal dam = herd.get(animal.getDamRegNum());
            str.append(dam).append("\n");

            if (herd.containsKey(dam.getSireRegNum())) {
                str.append(herd.get(dam.getSireRegNum())).append("\n");
            }

            if (herd.containsKey(dam.getDamRegNum())) {
                str.append(herd.get(dam.getDamRegNum())).append("\n");
            }
        }

        return str.toString();
    }

    public String countOffspring(String regNum) {
        StringBuilder str = new StringBuilder();

        int maleCount = 0;
        int femaleCount = 0;

        for (String key : herd.keySet()) {
            Animal animal = herd.get(key);

            if (animal.getSireRegNum().equals(regNum)
                    || animal.getDamRegNum().equals(regNum)) {

                if (animal.getGender() == 'm' || animal.getGender() == 'M') {
                    maleCount++;
                } else {
                    femaleCount++;
                }
            }
        }

        str.append("Number of male offspring: ").append(maleCount).append("\n");
        str.append("Number of female offspring: ").append(femaleCount).append("\n");

        return str.toString();
    }

    public String evaluateOffspring(String regNum) {
        StringBuilder str = new StringBuilder();

        str.append(countOffspring(regNum));

        return str.toString();
    }
}