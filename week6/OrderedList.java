import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Random;

public class OrderedList<T extends Comparable<T>> implements Iterable<T>{

	private Node first, last;
	private int size;

	private class Node{
		public Node next, previous;
		public T item;
	}

	public OrderedList(){
		first = null;
		last = null;
		size = 0;
	}

	public void add(T item){
		Node oldLast = last;
		last = new Node();
		last.item = item;
		last.next = null;
		last.previous = oldLast;
		if(isEmpty()){
			first = last;
		}else{
			oldLast.next = last;
		}
		size++;
	}

	public boolean contains(T item){
		for(Node i = first; i != null; i = i.next){
			if(i.item == item){
				return true;
			}
		}
		return false;
		
	}

	public int size(){
		return size;
	}
	
	public boolean isEmpty(){
		return first == null;
	}
	
	public Iterator<T> iterator(){
		return new OrderedListIterator();
	}

	private class OrderedListIterator implements Iterator<T> {
        private Node current = first;
                
        @Override
        public boolean hasNext() {
            return current != null;
        } 
                
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T item = current.item; 
            current = current.next; 
            return item;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

	private static boolean less(Comparable v, Comparable w) {
		return v.compareTo(w) < 0;
  	}

  	private void exchange(Node a, Node b) { 
		T temp = a.item;
		a.item = b.item;
		b.item = temp;

  	}
        
	public void sort(){
		for(Node i = first; i != null; i = i.next ){
			for(Node j = i; j.previous != null; j = j.previous){
				if(less(j.item, j.previous.item)){
					exchange(j, j.previous);
				}
			}
		}
	}
        
	public void shuffle() {
		Random rand = new Random();
		for (int i = 0; i < size; i++) {
			int j = rand.nextInt(i + 1);
			Node nodeI = getNodeAtIndex(i);
			Node nodeJ = getNodeAtIndex(j);
			exchange(nodeI, nodeJ);
		}
	}
	
	private Node getNodeAtIndex(int index) {
		Node current = first;
		for (int i = 0; i < index; i++) {
			current = current.next;
		}
		return current;
	}
        
	public boolean isSorted(){
		for(Node i = first; i != null && i.next != null; i = i.next){
			if(less(i.next.item,i.item)){
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		OrderedList<Integer> list = new OrderedList<>();
	
		// Add elements in an unsorted order
		list.add(5);
		list.add(1);
		list.add(4);
		list.add(2);
		list.add(3);
	
		// Print original list
		System.out.println("Original list:");
		for (Integer i : list) {
			System.out.print(i + " ");
		}
		System.out.println();
	
		// Sort the list and print
		list.sort();
		System.out.println("Sorted list:");
		for (Integer i : list) {
			System.out.print(i + " ");
		}
		System.out.println();
	
		// Check if the list is sorted
		System.out.println("Is sorted? " + list.isSorted());
	
		// Shuffle the list and print
		list.shuffle();
		System.out.println("Shuffled list:");
		for (Integer i : list) {
			System.out.print(i + " ");
		}
		System.out.println();
	
		// Check if list is sorted after shuffle
		System.out.println("Is sorted after shuffle? " + list.isSorted());
	}
}
