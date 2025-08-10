public class QuickSorting{

	public static void sort(Comparable[] a){
        shuffle(a);
        sortSubarray(a, 0, a.length - 1);
    }

    public static void shuffle(Comparable[] a){
		for (int i = 0; i < a.length; i++) {
			int j = (int) (Math.random() * (i+1));
			exchange(a,i,j);
		}
    }

	public static void sortSubarray(Comparable[] a, int lo, int hi){
        if(lo >= hi){
            return;
        }
        int pivot = partition(a,lo,hi);
        sortSubarray(a, lo, pivot - 1);
        sortSubarray(a, pivot + 1 , hi);
    }

	public static void insertionSort(Comparable[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            for (int j = i; j > lo && less(a[j], a[j - 1]); j--) {
                exchange(a, j, j - 1);
            }
        }
    }

	public static int partition(Comparable[] a, int lo, int hi){
        int i = lo;
        int j= hi + 1;
        while(true){
            while(lessOrEqual(a[++i],a[lo])){
                if(i == hi){
                    break;
                }
            }
            while(lessOrEqual(a[lo], a[--j])){
                if(j == lo){
                    break;
                }
            }
            if(i >= j){
                break;
            }
            exchange(a, i, j);
        }
        exchange(a, lo, j);
        return j;
    }
    
    public static int medianOfThree(Comparable[] a, int lo, int hi) {
        int n = hi - lo + 1;
    
        int i1 = lo + (int)(Math.random() * n);
        int i2 = lo + (int)(Math.random() * n);
        while (i2 == i1) {
            i2 = lo + (int)(Math.random() * n);
        }
        int i3 = lo + (int)(Math.random() * n);
        while (i3 == i1 || i3 == i2) {
            i3 = lo + (int)(Math.random() * n);
        }
        Comparable v1 = a[i1];
        Comparable v2 = a[i2];
        Comparable v3 = a[i3];
        if ((less(v1, v2) && less(v2, v3)) || (less(v3, v2) && less(v2, v1))) return i2;
        if ((less(v2, v1) && less(v1, v3)) || (less(v3, v1) && less(v1, v2))) return i1;
        return i3;
    }

	public static boolean lessOrEqual(Comparable a, Comparable b){
        return a.compareTo(b) <= 0;
    }

    public static boolean less(Comparable a, Comparable b){
        return a.compareTo(b) < 0;
    }

	public static void exchange(Comparable[] a, int i, int j){
        Comparable aux = a[i];
        a[i] = a[j];
        a[j] = aux; 
    }

    public static void main(String[] args){
        String[] array = {"F", "P", "A", "T","Q","B","M","C"};
        for(String s: array){
            System.out.print(s + " ");
        }
        System.out.println();
        sort(array);
        for(String s: array){
            System.out.print(s + " ");
        }
    }
}
