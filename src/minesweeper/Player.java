package minesweeper;

import java.util.Random;

public class Player {

	private Board board;
    private MyLinkedList moveHistory;
    private Random random;

    public Player(Board board) {
        this.board = board;
        this.moveHistory = new MyLinkedList();
        this.random = new Random();
    }

    
    public GameOutcome playTurn() {
        GameOutcome currentState = board.getGameState();
        if (currentState != GameOutcome.IN_PROGRESS) {
            return currentState;
        }

        int size = board.getSize();

        int unrevealedCount = 0;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board.getCell(r, c).getState() == CellState.HIDDEN) {
                    unrevealedCount++;
                }
            }
        }

	if (unrevealedCount == 0) {
            return board.getGameState();
        }

        int targetIndex = random.nextInt(unrevealedCount);
        int currentIndex = 0;
        int chosenRow = -1;
        int chosenCol = -1;

        outer:
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board.getCell(r, c).getState() == CellState.HIDDEN) {
                    if (currentIndex == targetIndex) {
                        chosenRow = r;
                        chosenCol = c;
                        break outer;
                    }
                    currentIndex++;
                }
            }
        }

        if (chosenRow == -1 || chosenCol == -1) {
            return board.getGameState();
        }

        boolean wasSafe = !board.getCell(chosenRow, chosenCol).isMine();

        board.revealCell(chosenRow, chosenCol);

        Move move = new Move(chosenRow, chosenCol, wasSafe);
        moveHistory.insert(move);

        return board.getGameState();
    }

    public MyLinkedList getMoveHistory() {
        return moveHistory;
    }
}
