# UNO Card Game (Java – Basic Console Version)

This is a **simple console implementation of UNO in Java**.
It focuses on the **core game mechanics** and is meant as a learning project, not a full, polished clone of the real game.

> ⚠️ Disclaimer: this is just the **basic functionality** – no fancy GUI, no full ruleset, and some UNO rules are simplified.

---

## 🎮 What this project does

* Simulates a **UNO-like card game** in the console.
* Supports **4 players**:

  * **Player 1** → you (human)
  * **Player 2, 3, 4** → simple CPU players
* Handles:

  * Dealing cards to players
  * A draw pile and a pile of played cards
  * Turn order and passing turns
  * Basic card matching (by **color**, **number/symbol**, or **wild** cards)
  * Win detection (when a player runs out of cards)

---

## 🧩 Card representation

Cards are stored as strings like:

* `R00`, `R05`, `R0B`, `R0+2`, `RCC`
* `G14`, `G1+4`
* `B09`, `Y1R`, etc.

Where:

* First character → **color**

  * `R` = Red
  * `G` = Green
  * `B` = Blue
  * `Y` = Yellow
* Remaining characters → **value / symbol**, for example:

  * `00–09`, `11–19` → numbers
  * `B` → Block / Skip (conceptually)
  * `R` → Reverse
  * `+2` → Draw Two
  * `+4` → Wild Draw Four
  * `CC` → Wild / Color Change

The deck is defined in the `deck[]` array and then loaded into a dynamic `Vector<String>`.

---

## 🧠 Game flow (high level)

1. The program:

   * Creates the full deck.
   * Shuffles it.
   * Deals **7 cards** to each of the 4 players.
   * Places the first card into `cards_played` as the starting card.

2. The game loop runs while there is **no winner**:

   * **Player 1 (you)**:

     * Sees their hand and the last card played.
     * Can type:

       * `play <index>` → to play a card from the hand
       * `pass` → to draw a card from the deck
     * The game checks if the chosen card is a valid play:

       * Same **color** OR
       * Same **symbol/value** OR
       * A **wild** card (e.g., contains `'C'`).
     * If the card is not valid, you draw 1 card and the turn passes.

   * **CPU players (2, 3, 4)**:

     * Loop through their hand and play the **first valid card** they find.
     * If they have no valid card, they draw one and pass.

3. The game checks after every turn:

   * If any player has **0 cards**, they are declared the **winner** and the game ends.

---

## 📂 Structure (main methods)

All the logic lives in `Main.java`:

* `main(...)`
  Sets up the game, initializes players and deck, and runs the main game loop.

* `startGame(...)`
  Shuffles the deck and deals the initial cards to all players.

* `shuffling_cards(...)`
  Uses `Collections.shuffle` to randomize the deck.

* `deal(...)`
  Deals 7 cards from the deck to a given player.

* `winner(...)`
  Checks if any player has an empty hand and prints who won.

* `play(...)`
  Moves a selected card from a player’s hand to the `cards_played` pile.

* `pass_turn(...)`
  Moves to the next player’s turn (supports direction, though reverse logic is not fully used).

* `add_cards(...)`
  Draws cards from the deck into a player’s hand.

* `print(...)`
  Prints your hand, the number of cards each CPU player has, and the last card played.

---

## ▶️ How to run

1. Make sure you have **Java** installed (JDK 8+ is fine).

2. Save the code as `Main.java` in a folder.

3. Open a terminal in that folder and compile:

   ```sh
   javac Main.java
   ```

4. Run the game:

   ```sh
   java Main
   ```

5. Follow the instructions in the console:

   * Type `play 0` → play the card at index `0` in your hand.
   * Type `pass` → draw a card and pass your turn.

---

## 🚧 Limitations & Notes

This project is intentionally **simple** and has several limitations:

* No GUI – **console only**.
* Some official UNO rules are **simplified** or not implemented:

  * No “UNO” call when you have 1 card left.
  * Special effects (Reverse, Skip, Draw Two, Draw Four, etc.) are not fully enforced as in the real game.
  * No color-selection step after playing a wild card.
* CPU logic is basic: it just plays the **first** valid card it finds.

The goal of this project is primarily to:

> 🎯 Practice Java basics, arrays/vectors, control flow, and simple game logic.

---

## 💡 Possible improvements

If you want to extend the project, some ideas:

* Replace `Vector<String>` with stronger types (e.g. `Card` class, `List<Card>`).
* Implement full UNO rules:

  * Reverse, Skip, +2, +4 logic.
  * Color selection for wild cards.
  * Force player to say “UNO”.
* Add a scoring system for multiple rounds.
* Build a small GUI with JavaFX or Swing.

---

Enjoy this little **UNO console clone** – it’s meant as a learning stepping stone, not a perfect game.
