public class WeightedQUPathCompressionUF {

    private int[] id;
    private int[] sz;

    public WeightedQUPathCompressionUF(int N){
        if (N <= 0){
            throw new IllegalArgumentException("Tamanho deve ser positivo!");
        }
        id = new int[N];
        sz = new int[N];
        for (int i = 0; i < N;i++){
            id[i] = i;
            sz[i] = 1;
        }
    }
    public int root(int p){
        while (p != id[p]){
            id[p] = id[id[p]];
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
        if(qroot == proot) return;
        if(sz[proot] < sz[qroot]){
            id[proot] = qroot;
            sz[qroot] += sz[proot];
        }else{
            id[qroot] = proot;
            sz[proot] += sz[qroot];
        }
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
        WeightedQUPathCompressionUF wqupc = new WeightedQUPathCompressionUF(6);
        System.out.println(wqupc);
        wqupc.union(1, 5);
        System.out.println(wqupc);
        System.out.println(wqupc.connected(5, 1));
        System.out.println(wqupc.connected(0, 1));
    }

}
