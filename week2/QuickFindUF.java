public class QuickFindUF {

    private int[] id;

    public QuickFindUF(int N){
        if (N <= 0){
            throw new IllegalArgumentException("Tamanho deve ser positivo!");
        }
        id = new int[N];
        for (int i = 0; i < N;i++){
            id[i] = i;
        }
    }

    public void union(int p, int q){
        int pid = id[p];
        int qid = id[q];
        for(int i = 0; i < id.length; i++){
            if(id[i] == pid){
                id[i] = qid;
            }
        }
    }
    public boolean connected(int p, int q){
        return id[p] == id[q];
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
        QuickFindUF qf = new QuickFindUF(6);
        System.out.println(qf);
        qf.union(1,5);
        System.out.println(qf);
        System.out.println(qf.connected(5, 1));
        System.out.println(qf.connected(0, 1));
    }
}
