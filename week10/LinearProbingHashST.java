import java.util.ArrayList;
import java.util.List;

public class LinearProbingHashST<Key,Value> {
 
        private Value[] values;
        private Key[] keys;

        private int M; //Tamanho dos arrays
        private int N; // número de itens

        public LinearProbingHashST(int M){
            if(M <= 0){
                throw new IllegalArgumentException("Tamanho Inválido");
            }
            this.keys = (Key[]) new Object[M];
            this.values = (Value[]) new Object[M];
            this.M = M;
        }

        private int hash(Key key){
            return (key.hashCode() & 0x7fffffff) % M;
        }

        public int size(){
            return N;
        }

        public boolean isEmpty(){
            return N == 0;
        }

        public boolean contains(Key key){
            return get(key) != null;
        }

        public Iterable<Key> keys() {
            List<Key> list = new ArrayList<>();
            for (int i = 0; i < M; i++) {
                if (keys[i] != null) {
                    list.add(keys[i]);
                }
            }
            return list;
        }

        public void delete(Key key){
            if(N <= 0 || !contains(key)){
                return;
            }
            int i = hash(key);
            while(!key.equals(keys[i])){
                i = (i + 1) % M;
            }

            keys[i] = null;
            values[i] = null;
            i = (i + 1 ) % M;
            while(keys[i] != null){
                Key k = keys[i];
                Value v = values[i];

                keys[i] = null;
                values[i] = null;

                N--;
                put(k,v);
                i = (i + 1) % M;

            }

            N--;

            if(N > 0 && N <= M / 8){
                resize(M/2);
            }
        }

        private void resize(int size){
            LinearProbingHashST<Key, Value> temp = new LinearProbingHashST<>(size);

            for(int i = 0; i < M; i++){
                if(keys[i] != null){
                    temp.put(keys[i], values[i]);
                }
            }
            this.keys = temp.keys;
            this.values = temp.values;
            this.M = size;
            
        }


        public void put(Key key, Value value){
            if( N >= M / 2){
                resize( 2 * M );
            }
            int i;
            for(i = hash(key); keys[i] != null; i = (i + 1) % M ){
                //se encontrar chave, substituir valor  e sair
                if(keys[i].equals(key)){
                    values[i] = value;
                    return;
                }
            }
            // colocar par chave -valor na posição I
            keys[i] = key;
            values[i] = value;
            N++;
        }

        public Value get(Key key){
            for(int i = hash(key); keys[i] != null; i = (i + 1) % M){
                if(key.equals(keys[i])){
                    return values[i];
                }
            }
            return null;
        }

        

        public void print(){
            String k = "Keys -> [";
            String v = "Values -> [";
            for(int i = 0; i < M; i++){
                if(keys[i] == null){
                    k += "null ";
                    v += "null ";
                }
                k += keys[i] + ", ";
                v += values[i] + ", ";
            }

            System.out.println(k);
            System.out.println(v);
        }


    public static void main(String[] args) throws Exception {
        LinearProbingHashST<String, Integer> st = new LinearProbingHashST<>(4);

        // 1. Inserção
        st.put("A", 1);
        st.put("B", 2);
        st.put("C", 3);
        st.put("D", 4); // Vai forçar resize
        st.print();

        // 2. Get
        System.out.println("st.get(\"A\") = " + st.get("A")); // Esperado: 1
        System.out.println("st.get(\"C\") = " + st.get("C")); // Esperado: 3
        System.out.println("st.get(\"Z\") = " + st.get("Z")); // Esperado: null

        // 3. Contains
        System.out.println("st.contains(\"B\") = " + st.contains("B")); // true
        System.out.println("st.contains(\"X\") = " + st.contains("X")); // false

        // 4. isEmpty
        System.out.println("st.isEmpty() = " + st.isEmpty()); // false

        // 5. size
        System.out.println("st.size() = " + st.size()); // 4

        // 6. delete
        st.delete("B");
        System.out.println("Após delete(\"B\"):");
        st.print();
        System.out.println("st.size() = " + st.size()); // 3
        System.out.println("st.contains(\"B\") = " + st.contains("B")); // false

        // 7. keys (Iterable)
        System.out.print("st.keys() = ");
        for (String k : st.keys()) {
            System.out.print(k + " ");
        }
        System.out.println();

        // 8. Inserção extra (testar resize up)
        st.put("E", 5);
        st.put("F", 6);
        st.put("G", 7);
        st.print();
        System.out.println("st.size() = " + st.size());

        // 9. Apagar tudo para testar isEmpty e resize down
        st.delete("A");
        st.delete("C");
        st.delete("D");
        st.delete("E");
        st.delete("F");
        st.delete("G");

        System.out.println("Após apagar todos os elementos:");
        System.out.println("st.isEmpty() = " + st.isEmpty()); // true
        st.print();
    }
}
