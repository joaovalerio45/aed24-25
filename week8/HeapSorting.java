public class HeapSorting{

	public static void sort(Comparable[] a){
        heapify(a, a.length);
        sortdown(a, a.length);
    }

	public static void heapify(Comparable[] a, int N){
        for (int k = (N / 2) - 1; k >= 0; k--){
            sink(a, k, N);
        }
    }

    public static void sortdown(Comparable[] a, int N) {
        while (N > 0) {
            exchange(a, 0, --N);
            sink(a, 0, N);
        }
    }

    private static void exchange(Comparable[] a, int i, int j){
        Comparable aux = a[i];
        a[i] = a[j];
        a[j] = aux;
    }

	public static void sink(Comparable[] a, int k, int N){
        while (left(k) < N) {
            int child = left(k);
            if (right(k) < N && less(a, child, right(k))) {
                child = right(k);
            }
            if (!less(a, k, child)) break;
            exchange(a, k, child);
            k = child;
        }
    }

    private static boolean less(Comparable[] a, int i, int j) {
        return a[i].compareTo(a[j]) < 0;
    }

	public static int parent(int k){
        return (k - 1) / 2;
    }

	public static int left(int k){
        return k * 2 + 1;
    }
	
    public static int right(int k){
        return k * 2 + 2;
    }
    
}