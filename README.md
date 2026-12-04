# Bulls and Cows Pedigree Database

This was the pedigree project for CSCI 160 at SMCC (Prof. Applin). The program reads a file of Holstein cattle records into a database and lets you look up an animal's family tree two generations back, and count how many male and female offspring an animal has.

## What I built

The menu driver (`BullsAndCows`) and the classification score classes were given to us. I wrote:

- `Animal`: the base class with the registration number, the sire's (father's) and dam's (mother's) registration numbers, gender, birth date, name and classification score
- `Bull` and `Cow`: extend `Animal`. A bull can have a `Proving` record and a cow can have a list of milk records (`LoctationRecord`, which is my typo for "Lactation")
- `Proving` and `LoctationRecord`
- `Database`: reads the file and stores every animal in a `HashMap<String, Animal>` with the registration number as the key. Then:
  - `printPedigree()` prints the animal, its sire and dam, and their parents if they are in the database
  - `countOffspring()` goes through the whole map and counts the animals whose sire or dam is the one you asked for

The file has a different number of lines for each animal (bulls and cows have different extra records), so in `Database` I look for the next line that has three 10-digit numbers to know where the next animal starts.

## How to run it

Open it in NetBeans and put `cattle10.txt` (small) or `cattle1000.txt` (1000 animals) under Project Properties > Run > Arguments. Or:

```text
javac -d out src/bullsandcows/*.java
java -cp out bullsandcows.BullsAndCows cattle1000.txt
```

Type the menu number and then a 10-digit registration number, like `0000000211`. The driver reads the keyboard with two different `Scanner`s, so it works when you type, but if you pipe all the input in at once it crashes.

## Example output

Real output with `cattle1000.txt`. Pedigree for `0000000211` (first two animals shown):

```text
Registration number : 0000000211
Name: Barb0
Born: 02-01-1915
Classification: n/a
No Milk Records

Registration number : 0000000982
Name: Ovid5
Born: 10-06-1990
Classification: n/a
Proving: n/a
...
```

Count offspring for bull `0000000986`, and a number that isn't in the file:

```text
Number of male offspring: 8
Number of female offspring: 7

Animal does not exist.
```

The data is made up, so some of it doesn't make sense, like a cow born in 1915 whose father was born in 1990.

## Limitations

- My file reading skips the extra records. Every animal is created with `null` for its classification score, proving and milk records, so the output always says "n/a" and "No Milk Records", even when the file has that data.
- "Evaluate Offspring" (menu option 3) is not really done. It just prints the same counts as option 2.
- I didn't do the extra credit with `cattle13.txt`.

## What I learned

- Using a `HashMap` to find a record by its key right away instead of searching a list
- Inheritance with `Animal`, `Bull` and `Cow`, and overriding `toString()` in each one
- Following references between records (animal -> sire -> sire's sire) like a small family tree
- Reading a file where the records don't all have the same size
- Writing unit tests in a `main()` method with the expected output, from `UnitTests.txt`

## Credits

- Starter code (`BullsAndCows` driver, `ClassificationScore`, `BullClassificationScore`, `CowClassificationScore`), data files, UML and unit tests: David Briggs and Anne Applin, CSCI 160 at SMCC
- `Animal`, `Bull`, `Cow`, `Proving`, `LoctationRecord` and `Database`: me, Joel Kalala
