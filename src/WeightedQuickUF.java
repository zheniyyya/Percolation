public class WeightedQuickUF {

    private int[] id; //root
    private int[] sz; //розмір компонента для коренів
    private int count; //disjoint sets

    public WeightedQuickUF (int N){
        count = N;
        id = new int[N];
        sz = new int[N];
        for (int i=0; i<N; i++){
            id[i] = i;
            sz[i] = 1;
        }
    }

    public int count (){ return count; }

    private int find (int p){
        while (p != id[p])
            p = id[p];
            return p;
    }

    public boolean connected (int p, int q){
      return find(p)==find(q);
    }

    public void union (int p, int q){
        int i = find(p);
        int j = find(q);
        if (i == j) return; // have already been union
        if (sz[i] < sz[j]) {
            id[i] = j;
            sz[j] += sz[i];
        }
        else {
            id[j] = i;
            sz[i] += sz[j];
        }
        count--;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i:id){
            sb.append(i).append(" ");
        }
        return sb.toString();
    }
}
