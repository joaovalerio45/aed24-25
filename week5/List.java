import java.util.Iterator;
import java.util.NoSuchElementException;

public class List<T> implements Iterable<T>{

        private Node first, last;
        int size;

        private class Node{
                public Node next;
                public Node previous;
                public T item;
        }

        public List(){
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
        
        public T get(int index){
                if (index < 0 || index >= size()){
                        throw new IllegalArgumentException("Índice inválido");
                }
                Node get = first;
                for(int i = 0; i != index; i++){
                        get = get.next;
                }
                return get.item;
        }

        public T remove(int index){
                if (index < 0 || index >= size()){
                        throw new IllegalArgumentException("Índice inválido");
                }
                Node remove = first;
                for(int i = 0; i != index; i++){
                        remove = remove.next;
                }
                if(remove.previous != null){
                        remove.previous.next = remove.next;
                }else{
                        first = remove.next;
                }
                if(remove.next != null){
                        remove.next.previous = remove.previous;
                }else{
                        last = remove.previous;
                }
                if(first == null){
                        last = null;
                }
                size--;
                return remove.item;
        }

        public boolean removeFirst(T item){
                Node remove = first;
                for(int i = 0; i < size; i++){
                        if(remove.item.equals(item)){
                                remove(i);
                                return true;
                        }
                        remove = remove.next;
                }
                return false;
        }

        public boolean removeLast(T item){
                Node remove = first;
                int index = -1;
                for(int i = 0; i < size; i++){
                        if(remove.item.equals(item)){
                                index = i;
                        }
                        remove = remove.next;
                }
                if(index != -1){
                        remove(index);
                        return true;
                }
                return false;
        }     

        public boolean removeAll(T item){
                Node remove = first;
                boolean hasRemoved = false;
                int index = 0;
            
                while (remove != null) {
                    if (remove.item.equals(item)) {
                        remove(index);
                        hasRemoved = true;
                    } else {
                        index++;
                    }
                    remove = remove.next;
                }    
                return hasRemoved;
        }
        
        public boolean isEmpty(){
                return first == null;
        }

        public boolean contains(T item){
                for(Node i = first; i != null; i = i.next){
                        if(i.item.equals(item)){
                                return true;
                        }
                }
                return false;
        }

        public int size(){
                return size;
        }

        public boolean isPalindrome(){
                Node leftPointer = first;
                Node rightPointer = last;
                for(int i = 0; i != size / 2;i++){
                        if(!leftPointer.item.equals(rightPointer.item)){
                                return false;
                        }
                        leftPointer = leftPointer.next;
                        rightPointer = rightPointer.previous;
                }
                return true;
        }

        public Iterator<T> iterator(){
                return new ListIterator();
        }

        private class ListIterator implements Iterator<T> {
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

        @Override
        public String toString() {
                StringBuilder sb = new StringBuilder("[");
                Iterator<T> i = iterator();
                while (i.hasNext()) {
                        sb.append(i.next());
                        if (i.hasNext())
                        sb.append(", ");
                }
                sb.append("]");
                return sb.toString();
        }
        public static void main(String[] args) {
                // Cria uma nova lista
                List<Integer> list = new List<>();
        
                // Testa adicionar itens
                System.out.println("Adicionando elementos...");
                list.add(1);
                list.add(2);
                list.add(3);
                list.add(4);
                list.add(5);
                list.add(2);
                System.out.println("Lista após adicionar: " + list);
        
                // Testa o tamanho da lista
                System.out.println("Tamanho da lista: " + list.size());
        
                // Testa o get
                System.out.println("Elemento no índice 2: " + list.get(2));  // Espera-se 3
        
                // Testa remove por índice
                System.out.println("Removendo elemento no índice 2...");
                list.remove(2);  // Espera-se remover o número 3
                System.out.println("Lista após remoção: " + list);
        
                // Testa o removeFirst
                System.out.println("Removendo o primeiro 2...");
                list.removeFirst(2);  // Espera-se remover o número 2
                System.out.println("Lista após remover o primeiro 2: " + list);
        
                // Testa o removeLast
                System.out.println("Removendo o último 4...");
                list.removeLast(4);  // Espera-se remover o número 4
                System.out.println("Lista após remover o último 4: " + list);
        
                // Testa o removeAll
                System.out.println("Adicionando mais elementos...");
                list.add(1);
                list.add(2);
                list.add(2);
                list.add(3);
                System.out.println("Lista antes de remover todos os 2: " + list);
                list.removeAll(2);  // Espera-se remover todos os números 2
                System.out.println("Lista após remover todos os 2: " + list);
        
                // Testa contains
                System.out.println("Lista contém o número 3? " + list.contains(3));  // Espera-se true
                System.out.println("Lista contém o número 2? " + list.contains(2));  // Espera-se false
        
                // Testa o isEmpty
                System.out.println("A lista está vazia? " + list.isEmpty());  // Espera-se false
        
                // Testa o isPalindrome
                // Vamos criar uma lista de números que é um palíndromo
                List<Integer> palindromeList = new List<>();
                palindromeList.add(1);
                palindromeList.add(2);
                palindromeList.add(3);
                palindromeList.add(2);
                palindromeList.add(1);
                System.out.println("A lista é palíndroma? " + palindromeList.isPalindrome());  // Espera-se true
        
                // Testa o toString
                System.out.println("A lista final é: " + list);
            }
}