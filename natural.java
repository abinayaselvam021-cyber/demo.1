public class natural {
    public static void main(String[] args) {

        int n = 10;   // You can change this number
        int sum = 0;

        System.out.println("Natural Numbers:");

        for(int i = 1; i <= n; i++) {
            System.out.print(i + " ");
            sum = sum + i;
        }

        System.out.println("\nSum of natural numbers: " + sum);
    }
}
