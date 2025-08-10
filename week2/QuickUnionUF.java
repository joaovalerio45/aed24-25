public class QuickUnionUF {

    private int[] id;

    public QuickUnionUF(int N){
        if (N <= 0){
            throw new IllegalArgumentException("Tamanho deve ser positivo!");
        }
        id = new int[N];
        for (int i = 0; i < N;i++){
            id[i] = i;
        }
    }

    public int root(int p){
        while (p != id[p]){
            p = id[p];
        }
        return p;
    }

    public boolean connected(int p, int q){
        return root(p) == root(q);
    }

    public void union(int p, int q){
        int proot = root(p);
        int qroot = root(q);
        id[qroot] = proot;
    }

    public String toString(){
        String output = "[";
        for(int i = 0; i < id.length; i++){
            output += id[i];
            if( i != id.length - 1){
                output += ", ";
            }
        }
        output += "]";
        return output;
    }

    public static void main(String[] args){
        QuickUnionUF qu = new QuickUnionUF(6);
        System.out.println(qu);
        qu.union(1, 5);
        System.out.println(qu);
        System.out.println(qu.connected(5, 1));
        System.out.println(qu.connected(0, 1));
    }
}
