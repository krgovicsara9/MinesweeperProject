package minesweeper;

public class MyLinkedList {

	 private NodeMove head;
	    private int size;

	    public MyLinkedList() {
	        this.head = null;
	        this.size = 0;
	    }

	    public void insert(Move move) {
	        NodeMove newNode = new NodeMove(move);

	        if (head == null) {
	            head = newNode;
	        } else {
	            NodeMove current = head;
	            while (current.getNext() != null) {
	                current = current.getNext();
	            }
	            current.setNext(newNode);
	        }

	        size++;
	    }

	    public NodeMove getHead() {
	        return head;
	    }

	    public int getSize() {
	        return size;
	    }

}
