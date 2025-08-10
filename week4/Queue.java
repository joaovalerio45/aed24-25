import java.util.Iterator;
import java.util.NoSuchElementException;

public class Queue <T> implements Iterable<T> {

    private Node first,last;
    int size;

    private class Node {
        public T item;
        public Node next;

    }

    public Queue(){
        first = null;
        last = null;
        size = 0;
    }

    public void enqueue(T item){
        Node oldlast = last;
        last = new Node();
        last.item = item;
        last.next = null;
        if(isEmpty()){
            first = last;
        }else{
            oldlast.next = last;
        }
        size++;
    }

	public T dequeue() {
        if(isEmpty()){
            throw new IllegalStateException("Underflow!");
        }
        T item = first.item;
        first = first.next;
        if(isEmpty()){
            last = null;
        }
        size--;
        return item;
    }

	public boolean isEmpty(){
        return first == null;
    }

	public int size(){
        return size;
    }

	public void shift(){
        if (size < 2) {
            return;
        }
        Node newLast = first;
        while (newLast.next != last) {
            newLast = newLast.next;
        }
        Node newFirst = last;
        newLast.next = null;
        last = newLast;
        newFirst.next = first;
        first = newFirst;
    }

	public Iterator<T> iterator(){
        return new QueueListIterator();
    }

    private class QueueListIterator implements Iterator<T> {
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
    
    public static void main(String[] args) throws Exception {
        Queue<Integer> queue = new Queue<>();

        // Testa o construtor e isEmpty()
        System.out.println("Fila criada. Está vazia? " + queue.isEmpty());
        
        // Testa o enqueue() e size()
        System.out.println("\nAdicionando elementos: 10, 20, 30, 40, 50");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        System.out.println("Tamanho da fila: " + queue.size());
        
        // Testa o iterator() (imprime a fila na ordem de inserção)
        System.out.println("\nFila (usando iterator):");
        for (Integer item : queue) {
            System.out.print(item + " ");
        }
        System.out.println();
        
        // Testa o dequeue()
        System.out.println("\nRemovendo um elemento (dequeue): " + queue.dequeue());
        System.out.println("Tamanho da fila após dequeue: " + queue.size());
        
        // Imprime a fila após o dequeue
        System.out.println("\nFila após dequeue (usando iterator):");
        for (Integer item : queue) {
            System.out.print(item + " ");
        }
        System.out.println();
        
        // Testa o shift()
        System.out.println("\nExecutando shift() - movendo o último elemento para o início");
        queue.shift();
        
        // Imprime a fila após o shift
        System.out.println("Fila após shift (usando iterator):");
        for (Integer item : queue) {
            System.out.print(item + " ");
        }
        System.out.println();
        
        // Testa dequeuing até esvaziar a fila
        System.out.println("\nEsvaziando a fila:");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println("\nFila esvaziada. Está vazia? " + queue.isEmpty());
    }
}
