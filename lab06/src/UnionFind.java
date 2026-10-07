public class UnionFind {
    // TODO: Instance variables
    private int[] parent;

    /* Creates a UnionFind data structure holding N items. Initially, all
       items are in disjoint sets. */
    public UnionFind(int N) {
        // TODO: YOUR CODE HERE
        if (N < 0) {
            throw new IllegalArgumentException("N cannot be negative");
        }
        parent = new int[N];
        for (int i = 0; i < N; i++) {
            parent[i] = -1;
        }
    }

    /* Returns the size of the set V belongs to.
    * find root, get the size, stored as - number*/
    public int sizeOf(int v) {
        // TODO: YOUR CODE HERE
        int root = find(v);
        return -parent[root];
    }

    /* Returns the parent of V. If V is the root of a tree, returns the
       negative size of the tree for which V is the root.
       check for validity, return parent*/
    public int parent(int v) {
        // TODO: YOUR CODE HERE
        if (v < 0 || v >= parent.length) {
            throw new IllegalArgumentException("Invalid");
        }

        return parent[v];
    }

    /* Returns true if nodes/vertices V1 and V2 are connected.
    * checks if the 2 items are in the same set / same roots*/
    public boolean connected(int v1, int v2) {
        // TODO: YOUR CODE HERE
        return find(v1) == find(v2);
    }

    /* Returns the root of the set V belongs to. Path-compression is employed
       allowing for fast search-time. If invalid items are passed into this
       function, throw an IllegalArgumentException. */
    public int find(int v) {
        // TODO: YOUR CODE HERE
        if (v < 0 || v >= parent.length) {
            throw new IllegalArgumentException("Invalid");
        }

        int root = v;
        while (parent[root] >= 0) {
            root = parent[root];
        }

        while (v != root) {
            int next = parent[v];
            parent[v] = root;
            v = next;
        }
        return root;
    }

    /* Connects two items V1 and V2 together by connecting their respective
       sets. V1 and V2 can be any element, and a union-by-size heuristic is
       used. If the sizes of the sets are equal, tie break by connecting V1's
       root to V2's root. Union-ing an item with itself or items that are
       already connected should not change the structure. */
    public void union(int v1, int v2) {
            // TODO: YOUR CODE HERE
            int root1 = find(v1);
            int root2 = find(v2);

            if (root1 == root2) {
                return;
            }

            int firstSize = -parent[root1];
            int secondSize = -parent[root2];

            if (firstSize <= secondSize) {
                parent[root2] = -(firstSize + secondSize);
                parent[root1] = root2;
            } else {
                parent[root1] = -(firstSize + secondSize);
                parent[root2] = root1;
        }
    }
}
