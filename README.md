# ece651-sp25-rn176-battleship

## Playing the Game

- `./gradlew` is in the repository root
- the actual application code lives under `app/`

Because of that, the commands in the handout need a small path adjustment.  
Everything else works the same.

---

## Run the game

From the repository root:

```bash
./gradlew installDist
./app/build/install/battleship/bin/battleship
tee app/src/test/resources/input.txt | ./app/build/install/battleship/bin/battleship| tee app/src/test/resources/output.txt

or
./gradlew installDist
cd app
./build/install/battleship/bin/battleship
tee src/test/resources/input.txt | ./build/install/battleship/bin/battleship | tee src/test/resources/output.txt

