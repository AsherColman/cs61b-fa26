import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    // TODO: Add any necessary instance variables.
    private int n;
    private boolean[][] open;
    private int openSites;
    private WeightedQuickUnionUF uf;
    private WeightedQuickUnionUF fullnessUf;
    private int virtualTop;
    private int virtualBottom;


    public Percolation(int N) {
        // TODO: Fill in this constructor.
        if (N <= 0) {
            throw new IllegalArgumentException();
        }
        n = N;
        open = new boolean[N][N];
        openSites = 0;
        virtualTop = N * N;
        virtualBottom = N * N + 1;
        uf = new WeightedQuickUnionUF(N * N + 2);
        fullnessUf = new WeightedQuickUnionUF(N * N + 1);
    }

    public void open(int row, int col) {
        // TODO: Fill in this method.
        validate(row, col);
        if (isOpen(row, col)) {
            return;
        }
        open[row][col] = true;
        openSites += 1;
        int index = xyTo1D(row, col);
        if (row == 0) {
            uf.union(index, virtualTop);
            fullnessUf.union(index, virtualTop);
        }
        if (row == n - 1) {
            uf.union(index, virtualBottom);
        }
        if (row > 0 && isOpen(row - 1, col)) {
            connect(index, xyTo1D(row - 1, col));
        }
        if (row < n - 1 && isOpen(row + 1, col)) {
            connect(index, xyTo1D(row + 1, col));
        }
        if (col > 0 && isOpen(row, col - 1)) {
            connect(index, xyTo1D(row, col - 1));
        }
        if (col < n - 1 && isOpen(row, col + 1)) {
            connect(index, xyTo1D(row, col + 1));
        }

    }

    public boolean isOpen(int row, int col) {
        // TODO: Fill in this method.
        validate(row, col);
        return open[row][col];
    }

    public boolean isFull(int row, int col) {
        // TODO: Fill in this method.
        validate(row, col);
        if (!isOpen(row, col)) {
            return false;
        }
        int index = xyTo1D(row, col);
        return fullnessUf.connected(index, virtualTop);

    }

    public int numberOfOpenSites() {
        // TODO: Fill in this method.
        return openSites;
    }

    public boolean percolates() {
        // TODO: Fill in this method.
        return uf.connected(virtualTop, virtualBottom);
    }

    // TODO: Add any useful helper methods (we highly recommend this!).
    // TODO: Remove all TODO comments before submitting.

    private int xyTo1D(int row, int col) {
        return row * n + col;
    }

    private void validate(int row, int col) {
        if (row < 0 || row >= n || col < 0 || col >= n) {
            throw new IndexOutOfBoundsException();
        }
    }

    private void connect(int first, int second) {
        uf.union(first, second);
        fullnessUf.union(first, second);
    }

}
