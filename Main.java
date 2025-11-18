import java.util.*;

public class Main {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Vector<String> cards = new Vector<String>();
    Vector<String> cards_played = new Vector<String>();
    Vector<String> player1 = new Vector<String>();
    Vector<String> player2 = new Vector<String>();
    Vector<String> player3 = new Vector<String>();
    Vector<String> player4 = new Vector<String>(); //The above lines of code create the dynamic arrays that store each player's cards and also the cards that are played during the game.
    String deck[] = { "R00", "R01", "R02", "R03", "R04", "R05", "R06", "R07", "R08", "R09", "R0B", "R0R", "R0+2", "RCC", "R11", "R12", "R13", "R14", "R15", "R16", "R17", "R18", "R19", "R1B", "R1R", "R1+2", "R1+4", "G00", "G01", "G02", "G03", "G04", "G05", "G06", "G07", "G08", "G09", "G0B", "G0R", "G0+2", "GCC", "G11", "G12", "G13", "G14", "G15", "G16", "G17", "G18", "G19", "G1B", "G1R", "G1+2", "G1+4", "B00", "B01", "B02", "B03", "B04", "B05", "B06", "B07", "B08", "B09", "B0B", "B0R", "B0+2", "BCC", "B11", "B12", "B13", "B14", "B15", "B16", "B17", "B18", "B19", "B1B", "B1R", "B1+2", "B1+4", "Y00", "Y01", "Y02", "Y03", "Y04", "Y05", "Y06", "Y07", "Y08", "Y09", "Y0B", "Y0R", "Y0+2", "YCC", "Y11", "Y12", "Y13", "Y14", "Y15", "Y16", "Y17", "Y18", "Y19", "Y1B", "Y1R", "Y1+2", "Y1+4" }; //This is the deck of cards that is used in the game.

    boolean dir = true;
    int turn = 0;
    for (int i = 0; i < deck.length; i++) {
      cards.add(deck[i]);
    }

startGame(cards, player1, player2, player3, player4); //This line starts the game.
    cards_played.add(cards.get(0));
    cards.remove(0);
    while (winner(player1, player2, player3, player4)) {
      // Your turn
      if (turn == 0) {
        print(player1, player2, player3, player4, cards_played);
        System.out.println("Enter 'play', a space, and the index of the card you wish to play from 0 to 6, or enter 'pass' to draw a card.");
        String action = input.next();
        if (action.equals("play")) {
          int card_to_play = input.nextInt();
           if (card_to_play > player1.size()) {
            System.out.println("Invalid index. Try again");
          }
          else if (player1.get(card_to_play).charAt(0) == cards_played.get(cards_played.size() - 1).charAt(0)) {
            play(player1, card_to_play, cards_played);
            turn = pass_turn(turn, dir);
          } else if (Character.toString(player1.get(card_to_play).charAt(1)).equals("C")) {
            play(player1, card_to_play, cards_played);
            turn = pass_turn(turn, dir);
          } else if (player1.get(card_to_play).charAt(2) == cards_played.get(cards_played.size() - 1).charAt(2)) {
            play(player1, card_to_play, cards_played);
            turn = pass_turn(turn, dir);
          } else {
            add_cards(player1, cards, 1);
            turn = pass_turn(turn, dir);
          }
        } else if (action.equals("pass")) {
          add_cards(player1, cards, 1);
          turn = pass_turn(turn, dir);
        }
        // CPU 1
      } else if (turn == 1) {
        for (int i = 0; i < player2.size(); i++) {
          if (player2.get(i).charAt(0) == cards_played.get(cards_played.size() - 1).charAt(0)) {
            play(player2, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (Character.toString(player2.get(i).charAt(1)).equals("C")) {
            play(player2, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (player2.get(i).charAt(2) == cards_played.get(cards_played.size() - 1).charAt(2)) {
            play(player2, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (i == player2.size() - 1) {
            add_cards(player2, cards, 1);
            turn = pass_turn(turn, dir);
            break;
          }
        }
        // CPU #2
      } else if (turn == 2) {
        for (int i = 0; i < player3.size(); i++) {
          if (player3.get(i).charAt(0) == cards_played.get(cards_played.size() - 1).charAt(0)) {
            play(player3, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (Character.toString(player3.get(i).charAt(1)).equals("C")) {
            play(player3, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (player3.get(i).charAt(2) == cards_played.get(cards_played.size() - 1).charAt(2)) {
            play(player3, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (i == player3.size() - 1) {
            add_cards(player3, cards, 1);
            turn = pass_turn(turn, dir);
            break;
          }
        }
        // CPU #3
      } else if (turn == 3) {
        for (int i = 0; i < player4.size(); i++) {
          if (player4.get(i).charAt(0) == cards_played.get(cards_played.size() - 1).charAt(0)) {
            play(player4, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (Character.toString(player4.get(i).charAt(1)).equals("C")) {
            play(player4, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (player4.get(i).charAt(2) == cards_played.get(cards_played.size() - 1).charAt(2)) {
            play(player4, i, cards_played);
            turn = pass_turn(turn, dir);
            break;
          } else if (i == player4.size() - 1) {
            add_cards(player4, cards, 1);
            turn = pass_turn(turn, dir);
            break;
          }

        }

      }

    }

  }


public static void deal(Vector<String> deck, Vector<String> cards_played) { 
//Method to deal the cards to the players. 
    for (int i = 0; i < 7; i++) {
      cards_played.add(deck.get(i));
      deck.remove(i);
    }
  }

public static void shuffling_cards(Vector<String> deck) { 
// Method that shuffles the cards in the deck.
    Collections.shuffle(deck);
  }

public static void startGame(Vector<String> deck, Vector<String> user, Vector<String> player2, Vector<String> player3, Vector<String> player4) {
  //This method calls the shuffle method to randomly shuffle the deck, then calls the deal method to deal the cards to each player.
    shuffling_cards(deck);
    deal(deck, user);
    deal(deck, player2); 
    deal(deck, player3); 
    deal(deck, player4);
  }

public static boolean winner(Vector<String> player1, Vector<String> player2, Vector<String> player3,
      Vector<String> player4) {
//What this method does is verify if any player's hand runs out of cards. If so, it returns who is the winner and false.
    if (player1.size() == 0) {
      System.out.println("You've won!");
      return false;
    } else if (player2.size() == 0) { 
      System.out.println("Player 2 has won the game!"); 
      return false; 
    } else if (player3.size() == 0) {
      System.out.println("Player 3 has won the game!");
      return false;
    } else if (player4.size() == 0) {
      System.out.println("Player 4 has won the game!");
      return false;
    } else {
      return true;
    }
  }

public static void play(Vector<String> player, int index, Vector<String> cards_played) {
//This method is used so that the user can play the card they select and add it to the arrangement called played cards.
    cards_played.add(player.get(index));
    player.remove(index);
  }

public static int pass_turn(int turn, boolean dir) {
//As the name indicates, this method is used to pass a turn if a player takes a card from the deck because he has no cards to play on his turn.
    if (dir) {
      turn++;
      if (turn > 3) {
        turn -= 4;
      } else if (turn < 0) {
        turn += 4;
      }
    } else {
      turn--;
      if (turn > 3) {
        turn -= 4;
      } else if (turn < 0) {
        turn += 4;
      }
    }
    return turn;
}


public static void add_cards(Vector<String> player, Vector<String> deck, int num_cards) {
//This method deals a new card to the user when he or she has no cards to play.
    for (int i = 0; i < num_cards; i++) {
      player.add(deck.get(0));
      deck.remove(0);
    }

}

public static void print(Vector<String> player1, Vector<String> player2, Vector<String> player3,
      Vector<String> player4, Vector<String> cards_played) {
//This method prints the game instructions and how each turn played plays out.
    System.out.println("----------------------------------------------------");
    System.out.println("Your hand = " + player1);
    System.out.println("Player 2 cards = " + player2.size());
    System.out.println("Player 3 cards = " + player3.size());
    System.out.println("Player 4 cards = " + player4.size());
    System.out.println("Last Card Played= " + cards_played.get(cards_played.size() - 1));
  }
}
