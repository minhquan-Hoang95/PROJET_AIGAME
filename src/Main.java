
import controllers.NormalSowStrategy;
import controllers.RuleController;
import controllers.SowStrategy;
import models.*;

import java.util.List;
import java.util.Scanner;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Board board = new Board();
        Player player1 = new Player(0, "Player 1");
        Player player2 = new Player(1, "Player 2");
        Player[] players = { player1, player2 };

        RuleController ruleController = new RuleController();
        MoveFactory moveFactory = new MoveFactory(board, ruleController, players);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Mancala-like Game (full 2-player loop)");
        System.out.println("Moves: N R, N B, N TR, N TB   (e.g. 5R, 8B, 4TR, 7TB)");
        System.out.println("Player 1 owns odd holes (1,3,5,...,15)");
        System.out.println("Player 2 owns even holes (2,4,6,...,16)");
        System.out.println();

        int currentPlayerIndex = 0; // start with Player 1

        // -------- main game loop --------
        while (true) {
            Player current = players[currentPlayerIndex];
            Player opponent = players[1 - currentPlayerIndex];

            // show board & scores
            System.out.println();
            System.out.println("====================================");
            System.out.printf("Captured: P1=%d  P2=%d%n",
                    player1.getCaptured(), player2.getCaptured());
            System.out.printf("Current player: %s (%s holes)%n",
                    current.getName(),
                    current.getIndex() == 0 ? "odd" : "even");
            board.print();

            // check for game over
            if (ruleController.isGameOver(board, players)) {
                System.out.println("Game over!");
                int w = ruleController.winner(players);
                if (w == -1) {
                    System.out.println("Result: Draw.");
                } else {
                    System.out.printf("Winner: %s%n", players[w].getName());
                }
                break;
            }

            // ask for a move
            System.out.printf("%s, enter your move (e.g. 5R, 8B, 4TR, 7TB):%n", current.getName());
            System.out.print("> ");
            String moveText = scanner.nextLine();

            if (moveText == null) {
                System.out.println("Input ended. Exiting game.");
                break;
            }
            moveText = moveText.trim();
            if (moveText.isEmpty()) {
                System.out.println("Empty move. Please type something.");
                continue;
            }

            MoveCommand command = moveFactory.createMove(moveText, current);
            if (command == null) {
                // invalid syntax or unknown type
                System.out.println("Could not create a move from your input. Try again.");
                continue; // same player tries again
            }

            boolean ok = command.execute();
            if (!ok) {
                System.out.println("Move was illegal and not applied. Try again.");
                continue; // same player tries again
            }

            // move succeeded -> switch player
            currentPlayerIndex = 1 - currentPlayerIndex;
        }

        System.out.println();
        System.out.println("Final board:");
        board.print();
        System.out.printf("Final captured: P1=%d  P2=%d%n",
                player1.getCaptured(), player2.getCaptured());
    }
}

