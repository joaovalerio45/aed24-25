import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ST<Key extends Comparable<Key>, Value> {

    private class Node {
        public Key key;
        public Value value;
        public Node left;
        public Node right;
        
        public int size;
        
        public Node(Key key, Value value, int size){
            this.key = key;
            this.value = value;
            this.size = size;
        }
    }

    private Node root;

    public ST(){

    }

    public boolean isEmpty(){
        return root == null;
    }

    public Value get(Key key){
        return get(root, key);
    }

    private Value get(Node node, Key key){

        if(node == null){
            return null;
        }
        int cmp = key.compareTo(node.key);
        if(cmp < 0){
            return get(node.left,key);
        }else if(cmp > 0){
            return get(node.right,key);
        }else{
            return node.value;
        }
    }

    public void put(Key key, Value val){
        root = put(root, key, val);
    }

    private Node put(Node node, Key key, Value val){
        if(node == null){
            return new Node(key, val, 1);
        }
        int cmp = key.compareTo(node.key);
        if(cmp < 0 ){
            node.left = put(node.left, key, val);
        }else if( cmp > 0){
            node.right = put(node.right, key, val);
        }else{
            node.value = val;
        }
        node.size = 1 + size(node.left) + size(node.right);
        return node;
    }

    public int size(){
        return size(root);
    }

    private int size(Node node){
        if(node == null){
            return 0;
        }
        return node.size;
    }

    public Key min(){
        if(root == null){
            throw new NoSuchElementException("A árvore está vazia");
        }
        return min(root);
    }

    private Key min(Node node){
        if(node.left == null){
            return node.key;
        }else{
            return min(node.left);
        }
    }

    public Key max(){
        if(root == null){
            throw new NoSuchElementException("A árvore está vazia");
        }
        return max(root);
    }

    private Key max(Node node){
        if(node.right == null){
            return node.key;
        }else{
            return max(node.right);
        }
    }

    public void deleteMin(){
        root = deleteMin(root);
    }

    private Node deleteMin(Node node){
        if(node.left == null){
            return node.right;
        }else{
            node.left = deleteMin(node.left);
            node.size = 1 + size(node.left) + size(node.right);
            return node;
        }
    }

    public void deleteMax(){
        root = deleteMax(root);
    }

    private Node deleteMax(Node node){
        if(node.right == null){
            return node.left;
        }else{
            node.right = deleteMax(node.right);
            node.size = 1 + size(node.right) + size(node.left);
            return node;
        }
    }

    public void delete( Key key){
        root = delete(root, key);
    }

    private Node delete(Node node, Key key){
        if(node == null)
            return null;
        int cmp = key.compareTo(node.key);
        if(cmp < 0 )
            node.left = delete(node.left, key);
        else if(cmp > 0)
            node.right = delete(node.right,key);
        else{
            if(node.right == null)
                return node.left;
            else if(node.left == null)
                return node.right;
            else{
                node.key = min(node.right);
                node.value = get(node.right, node.key);
                node.right = deleteMin(node.right);
            }
        }
        node.size = 1 + size(node.left) + size(node.right);
        return node;
    }


    public boolean contains(Key key){
        return (get(key) != null);
    }

    public int height(){
        return height(root);
    }

    private int height(Node node){
        if(node == null){
            return 0;
        }
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        if(leftHeight > rightHeight){
            return 1 + leftHeight;
        }else{
            return 1 + rightHeight;
        }
    }

    public Key floor(Key key){
        Node node = floor(root, key);
        if (node == null){
            return null;
        }
        return node.key;
    }

    private Node floor(Node node, Key key){
        if (node == null) {
            return null;
        }
        int cmp = key.compareTo(node.key);

        if (cmp == 0) {
            return node;
        } else if (cmp < 0) {
            return floor(node.left, key);
        } else {
            Node temp = floor(node.right, key);
            if (temp != null){
                return temp;
            }
            else{
                return node;
            }
        }
    }
    
    
    public Key ceiling(Key key){
        Node node = ceiling(root,key);
        if (node == null){
            return null;
        }
        return node.key;
    }

    private Node ceiling(Node node, Key key){
        if (node == null) {
            return null;
        }
        int cmp = key.compareTo(node.key);

        if(cmp == 0){
            return node;
        }else if(cmp > 0){
            return ceiling(node.right, key);
        }else{
            Node temp = ceiling(node.left,key);
            if (temp != null){
                return temp;
            }else{
                return node;
            }
        }
    }

    public int rank(Key key) {
        return rank(key, root);
    }
    
    private int rank(Key key, Node node) {
        if (node == null){
            return 0;
        }
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            return rank(key, node.left);
        } else if (cmp > 0) {
            return 1 + size(node.left) + rank(key, node.right);
        } else {
            return size(node.left);
        }
    }

    public Key select(int k) {
        if (k < 0 || k >= size()){
            throw new IllegalArgumentException("Rank inválido");
        }
        Node node = select(root, k);
        return node.key;
    }
    
    private Node select(Node node, int k) {
        if (node == null) return null;
    
        int t = size(node.left);
    
        if (k < t) {
            return select(node.left, k);
        } else if (k > t) {
            return select(node.right, k - t - 1);
        } else {
            return node;
        }
    }

    public int size(Key lo, Key hi) {
        return size(root, lo, hi);
    }
    
    private int size(Node node, Key lo, Key hi) {
        if (node == null) return 0;
    
        int cmpLo = lo.compareTo(node.key);
        int cmpHi = hi.compareTo(node.key);
    
        if (cmpLo > 0) {
            return size(node.right, lo, hi);
        } else if (cmpHi < 0) {
            return size(node.left, lo, hi);
        } else {
            return 1 + size(node.left, lo, hi) + size(node.right, lo, hi);
        }
    }

    public Iterable<Key> keys() {
        if (isEmpty()) return new ArrayList<>();
        return keys(min(), max());
    }

    public Iterable<Key> keys(Key lo, Key hi) {
        List<Key> list = new ArrayList<>();
        keys(root, list, lo, hi);
        return list;
    }

    private void keys(Node node, List<Key> list, Key lo, Key hi) {
        if (node == null) return;

        int cmpLo = lo.compareTo(node.key);
        int cmpHi = hi.compareTo(node.key);

        if (cmpLo < 0) {
            keys(node.left, list, lo, hi);
        }

        if (cmpLo <= 0 && cmpHi >= 0) {
            list.add(node.key);
        }

        if (cmpHi > 0) {
            keys(node.right, list, lo, hi);
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
