package models;

import controllers.RuleController;

public abstract class AbstractMoveCommand implements MoveCommand {

    protected final Board board;
    protected final RuleController ruleController;
    protected final Player currentPlayer;
    protected final Player opponent;
    protected final int holeIndex; // starting hole (0-based)

    protected AbstractMoveCommand(Board board,
                                  RuleController ruleController,
                                  Player currentPlayer,
                                  Player opponent,
                                  int holeIndex) {
        this.board = board;
        this.ruleController = ruleController;
        this.currentPlayer = currentPlayer;
        this.opponent = opponent;
        this.holeIndex = holeIndex;
    }
}

