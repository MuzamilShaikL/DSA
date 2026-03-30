public class Patterns {

    public static void main(String[] args) {
        printPattern(4);
    }

    public static void printPattern(int n) {
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                System.out.print(4 + " ");
            }
            System.out.println();
        }

    }
}
