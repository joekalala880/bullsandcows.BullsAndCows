# Bulls and Cows

Pedigree database for Holstein cattle, from CSCI 160 at SMCC (Prof. Applin). It reads a file of animals into a `HashMap<String, Animal>` keyed by registration number. From the menu you can print an animal's pedigree two generations back, or count its male and female offspring.

The driver and the classification score classes were starter code (David Briggs, Anne Applin). I wrote `Animal`, `Bull`, `Cow`, `Proving`, `LoctationRecord` (yes, that's a typo for Lactation) and `Database`. Animals in the file don't all have the same number of lines, so `Database` looks for the next line with three 10-digit numbers to find where the next record starts.

```
javac -d out src/bullsandcows/*.java
java -cp out bullsandcows.BullsAndCows cattle1000.txt
```

With `cattle1000.txt`, counting offspring for bull `0000000986` gives 8 male and 7 female.

The driver uses two `Scanner`s on the keyboard, so it works when you type but not if you pipe input in. My reader skips the classification, proving and milk records (they're stored as `null`), and "Evaluate Offspring" just prints the same counts as "Count Offspring".
