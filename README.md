# Bulls and Cows (Holstein Pedigree Database)

This is the pedigree project from CSCI 160 at SMCC with Prof. Applin (2023). The program reads a file of registered Holstein cattle into a database, and then you can look up an animal's family tree two generations back or count how many male and female offspring it has.

## Running it

```
javac -d out src/bullsandcows/*.java
java -cp out bullsandcows.BullsAndCows cattle1000.txt
```

In NetBeans, put `cattle10.txt` (10 animals) or `cattle1000.txt` (1,000 animals) under Project Properties > Run > Arguments. The menu asks for a choice and then a 10-digit registration number like `0000000211`. The driver reads the keyboard with two separate `Scanner` objects, so it works when you type, but it crashes if you pipe all the input in at once.

Real output with `cattle1000.txt`. Pedigree of `0000000211` (the first two animals of the tree):

```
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

Counting offspring for bull `0000000986`, and then a number that isn't in the file:

```
Number of male offspring: 8
Number of female offspring: 7

Animal does not exist.
```

The data is made up for the class, so some of it doesn't make sense, like a cow born in 1915 whose father was born in 1990.

## How it's built

The driver (`BullsAndCows`) and the classification score classes (`ClassificationScore`, `BullClassificationScore`, `CowClassificationScore`) were starter code from David Briggs and Anne Applin. My classes are `Animal`, `Bull`, `Cow`, `Proving`, `LoctationRecord` (that's my typo for "Lactation", it stuck) and `Database`.

`Animal` has the registration number, the sire's (father's) and dam's (mother's) registration numbers, gender, birth date, name and classification. `Bull` adds a `Proving` record, and `Cow` adds a list of milk records. Each one overrides `toString()` for the pedigree output.

`Database` keeps every animal in a `HashMap<String, Animal>` with the registration number as the key. `printPedigree()` looks up the animal, then its sire and dam, then their parents, and prints the ones that are in the map. `countOffspring()` goes through every animal in the map and counts the ones whose sire or dam is the number you asked for.

## The file reader

The file reader is the part that changed the most. The animals don't all take the same number of lines. A bull can have a proving record and a cow can have several milk records after the basic lines. My December 2023 version (I still have it on my laptop) read each animal with a fixed list of `next()` and `nextInt()` calls. It crashes on `cattle1000.txt` with "Expected an integer ... but found something else", and then every search says "Animal does not exist."

The `Animal`, `Bull`, `Cow` and `Database` files in this repo are dated June 2026, just before the project went on GitHub, so they're newer than my class version. This `Database` reads the first three lines of each animal and then looks for the next line with three 10-digit numbers to know where the next animal starts. That works for the whole file, but it skips the extra records, so every animal is stored with `null` for its classification, proving and milk records. That's why the output always says "n/a" and "No Milk Records".

## Unit tests

The class gave us unit tests with the expected output (`UnitTests.txt`), and I put them in the `main()` methods of `Proving`, `LoctationRecord` and `Animal`. Running them now:

- `Animal` matches the expected output except for one character (`Date:` instead of `Date =`).
- `LoctationRecord` calculates the right values (913, 131 and 8 pounds of butterfat), but prints them in a different format than expected.
- `Proving` prints `bullsandcows.Proving@1dbd16a6` instead of its data, because I never overrode `toString()` in that class.

Other things that aren't finished: "Evaluate Offspring" (option 3) just prints the same counts as option 2, and I didn't do the extra credit with `cattle13.txt`. `testing.txt` is the professor's handout about choosing test cases, using this project as the example.
