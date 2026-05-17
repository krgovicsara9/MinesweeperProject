package minesweeper;

public class Cell {

	private boolean isMine;
	private CellState state;
	private int adjacentMines;
	
	public Cell(boolean isMine) {
		this.isMine = isMine;
		this.state = CellState.HIDDEN;
		this.adjacentMines = 0;
	}

	public boolean isMine() {
		return isMine;
	}

	public CellState getState() {
		return state;
	}

	public int getAdjacentMines() {
		return adjacentMines;
	}

	public void setState(CellState state) {
		this.state = state;
	}

	public void setAdjacentMines(int adjacentMines) {
		this.adjacentMines = adjacentMines;
	}
	
	
}
