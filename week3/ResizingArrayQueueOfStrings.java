public class ResizingArrayQueueOfStrings {
    private String[] queue;
    private int first;
    private int last;


    public ResizingArrayQueueOfStrings() {
        queue = new String[2];
        first = -1;
        last = -1;
    }
    
    public int next(int index){
        return (index + 1) % queue.length;
    }
    
    public int previous(int index) {
        return (index - 1 + queue.length) % queue.length;
    }

    public String dequeue() { 
        if (first == -1){
            throw new IllegalArgumentException("Underflow!");
        }
        String item = queue[first];
        queue[first] = null;
        if(first == last){
            first = -1;
            last = -1;
        }else{
            first = next(first);
        }
        if(size() <= queue.length / 4 && size() >= 1){
            resize(queue.length / 2);
        }
        return item;
    }

    public void enqueue(String item) {
        if(size() == queue.length){
            resize(queue.length * 2);
        }
        queue[next(last)] = item;
        last = next(last);
        if(first == -1){
            first = 0;
        }
        
    }

    public boolean isEmpty(){
        return first == -1;
    }

	public int size(){
        if(first == -1){
            return 0;
        }else{
            if(first <= last){
                return last - first + 1;
            }else{
                return queue.length - first + last + 1;
            }
        }
    }

	public void shift(){
        if (isEmpty() || first == last) {
            return;
        }
        String lastElement = queue[last];
        for (int i = last; i != first; i = previous(i)) {
            queue[i] = queue[previous(i)];
        }
        queue[first] = lastElement;
    }
    
    public void resize(int capacity){
        String[] copy = new String[capacity];
        int j = 0;
        if(first <= last){
            for(int i = first; i <= last; i++){
                copy[j++] = queue[i];
            }
        }
        if(first > last){
            for(int i = first; i != next(last); i = next(i)){
                copy[j++] = queue[i];
            }
        }
        queue = copy;
        first = 0;
        last = j - 1;
    }

    @Override
    public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Queue: [");
            if (isEmpty()) {
                sb.append("] (first: ").append(first).append(", last: ").append(last).append(")");
                return sb.toString();
            }
            for (int i = 0; i < queue.length; i++) {
                if (queue[i] == null) {
                    sb.append("null");
                } else {
                    sb.append(queue[i]);
                }
                if (i == first) {
                    sb.append(" (first)");
                } else if (i == last) {
                    sb.append(" (last)");
                }
                if (i != queue.length - 1) {
                    sb.append(", ");
                }
            } 
            sb.append("] (first: ").append(first).append(", last: ").append(last).append(")");
            return sb.toString();
    }
    public static void main(String[] args) {
        ResizingArrayQueueOfStrings queue = new ResizingArrayQueueOfStrings();
    
        // Test: Enqueueing elements
        System.out.println("Enqueueing items...");
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        System.out.println("Queue after enqueuing 3 items: " + queue);
        
        // Test: Dequeueing one element
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Queue after one dequeue: " + queue);
        
        // Test: Enqueue more elements to cause resizing
        queue.enqueue("D");
        queue.enqueue("E");
        System.out.println("Queue after enqueuing 2 more items: " + queue);
    
        // Test: Dequeue until empty
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Queue after dequeuing 3 items: " + queue);
        
        // Test: Check empty queue
        System.out.println("Is queue empty? " + queue.isEmpty());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Is queue empty? " + queue.isEmpty());
        
        // Test: Enqueueing more elements after resizing
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        queue.enqueue("D");
        System.out.println("Queue after enqueuing 4 items: " + queue);
        // Test: Shifting elements
        System.out.println("Shifting elements...");
        queue.shift();
        System.out.println("Queue after one shift: " + queue);
        queue.shift();
        System.out.println("Queue after two shifts: " + queue);
        queue.shift();
        System.out.println("Queue after three shifts: " + queue);
    }
}