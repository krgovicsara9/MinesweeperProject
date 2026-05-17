package minesweeper;

public class CoordinateQueue {

	private static class CoordinateNode {
		int row;
		int col;
		CoordinateNode next;
		
		CoordinateNode(int row, int col) {
			this.row = row;
			this.col = col;
			this.next = null;
		}
	}
	
	private CoordinateNode front;
	private CoordinateNode back;
	private int size;
	
	public CoordinateQueue() {
		front = null;
		back = null;
		size = 0;
	}
	
	public void enqueue(int row, int col) {
		CoordinateNode newNode = new CoordinateNode(row, col);
		
		if(isEmpty()) {
			front = newNode;
			back = newNode;
		} else {
			back.next = newNode;
			back = newNode;
		}
		size++;
	}
	
	public int[] dequeue() {
		if(isEmpty()) {
			throw new RuntimeException("Queue is empty - cannot dequeue");
		}
		
		int row = front.row;
		int col = front.col;
		
		front = front.next;
		
		if(front == null) {
			back = null;
		}
		
		size--;
		
		return new int[] {row, col};
	}
	
	public boolean isEmpty() {
		return size == 0;
	}
	
	public int size() {
		return size;
	}
}
