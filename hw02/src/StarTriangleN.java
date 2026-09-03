public class StarTriangleN {
    /**
     * Prints a right-aligned triangle of stars ('*') with N lines.
     * The first row contains 1 star, the second 2 stars, and so on.
     */
    public static void starTriangle(int N) {
        // TODO: Fill in this function
        for (int row = 1; row <= N; row++) {
            for (int space = 1; space <= N - row; space++) {
                IO.print(" ");
            }

            for (int star = 1; star <= row; star++) {
                IO.print("*");
            }

            IO.println();
        }
    }

    void main() {
        starTriangle(7);
    }
}
