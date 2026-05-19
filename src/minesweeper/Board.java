package minesweeper;

import java.util.Random;

public class Board {

	
	private int size;
	private Cell[][] grid;
	private int numberOfMines; 
	
	public Board(int size, int numberOfMines) {
		
		if(size <= 0) {
			throw new IllegalArgumentException("Size must be positive. Got: " + size);
		}
		if(numberOfMines < 0 || numberOfMines >= size * size) {
			throw new IllegalArgumentException("The number of mines must be >= 0 and < " + (size * size) + ". Got: " + numberOfMines);
		}
		
		this.size = size;
		this.numberOfMines = numberOfMines;
		
		grid = new Cell[size][size];
		for(int r = 0; r < size; r++) {
			for(int c = 0; c < size; c++) {
				grid[r][c] = new Cell(false);
			}
		}
		
		placeMines();
		
		calculateAdjacentMines();
	}
	
	private void placeMines() {
		Random random = new Random();
		int minesPlaced = 0;
		
		while(minesPlaced < numberOfMines) {
			int r = random.nextInt(size);
			int c = random.nextInt(size);
			
			if(!grid[r][c].isMine()) {
				grid[r][c] = new Cell(true);
				minesPlaced++;
			}
		}
	}
	
	private void calculateAdjacentMines() {
		
		int dx[] = {-1, -1, -1, 0, 0, 1, 1, 1};
		int dy[] = {-1, 0, 1, -1, 1, -1, 0, 1};
		
		for(int r = 0; r < size; r++) {
			for(int c = 0; c < size; c++) {
				if(grid[r][c].isMine()) {
					continue;
				}
				int count = 0;
				for(int d = 0; d < 8; d++) {
					int nr = r + dx[d];
					int nc = c + dy[d];
					
					if(nr >= 0 && nr < size && nc >= 0 && nc < size) {
						if(grid[nr][nc].isMine()) {
							count++;
						}
					}
				}
				grid[r][c].setAdjacentMines(count);
			}
		}
	}
	
	public void revealCell(int row, int col) {
		
		Cell clicked = grid[row][col];
		
		if(clicked.getState() == CellState.REVEALED) {
			return;
		}
		if(clicked.getState() == CellState.FLAGGED) {
			return;
		}
		
		clicked.setState(CellState.REVEALED);
		
		if(clicked.isMine()) {
			return;
		}
		
		if(clicked.getAdjacentMines() > 0) {
			return;
		}
		
		int dx[] = {-1, -1, -1, 0, 0, 1, 1, 1};
		int dy[] = {-1, 0, 1, -1, 1, -1, 0, 1};
		
		CoordinateQueue queue = new CoordinateQueue();
		
		queue.enqueue(row, col);
		
		while(!queue.isEmpty()) {
			int[] current = queue.dequeue();
			int r = current[0];
			int c = current[1];
			
			for(int d = 0; d < 8; d++) {
				int nr = r + dx[d];
				int nc = c + dy[d];
				
				if(nr < 0 || nr >= size || nc < 0 || nc >= size) {
					continue;
				}
				
				Cell neighbor = grid[nr][nc];
				
				if(neighbor.getState() == CellState.REVEALED) {
					continue;
				}
				if(neighbor.getState() == CellState.FLAGGED) {
				    continue;
				}
				if(neighbor.isMine()) {
					continue;
				}
				
				neighbor.setState(CellState.REVEALED);
				
				if(neighbor.getAdjacentMines() == 0) {
					queue.enqueue(nr, nc);
				}
			}
		}
	}
	
	public GameOutcome getGameState() {
		
		boolean allSafeRevealed = true;
		
		for(int r = 0; r < size; r++) {
			for(int c = 0; c < size; c++) {
				Cell cell = grid[r][c];
				
				if(cell.isMine() && cell.getState() == CellState.REVEALED) {
					return GameOutcome.DEFEAT;
				}
				
				if(!cell.isMine() && cell.getState() != CellState.REVEALED) {
					allSafeRevealed = false;
				}
			}
		}
		
		return allSafeRevealed ? GameOutcome.VICTORY : GameOutcome.IN_PROGRESS;
	}

	public int getSize() {
		return size;
	}

	public Cell getCell(int row, int col) {
		return grid[row][col];
	}

	public int getNumberOfMines() {
		return numberOfMines;
	}
	
	
}
