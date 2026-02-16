/**
 * Write a description of class DoubleNode here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class DoubleNode<E> {
	private DoubleNode<E> next;
	private DoubleNode<E> previous;
	private E value;
	
	public DoubleNode(E value) {
		next = null;
		previous = null;
		this.value = value;
	}
	
	public DoubleNode<E> getNext() {
		return next;
	}
	
	public DoubleNode<E> getPrevious() {
		return previous;
	}
	
	public E getValue() {
		return value;
	}
	
	public void setNext(DoubleNode<E> newNext) {
		next = newNext;
	}
	
	public void setPrevious(DoubleNode<E> newPrevious) {
		previous = newPrevious;
	}
	
	public void setValue(E value) {
		this.value = value;
	}
}
