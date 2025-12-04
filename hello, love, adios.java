import java.util.Scanner;

class hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String n = sc.nextLine();

        System.out.println("Enter your age:");
        int a = sc.nextInt();

        System.out.println("Enter three numbers");
        System.out.print("Number 1: ");
        int n1 = sc.nextInt();

        System.out.print("Number 2: ");
        int n2 = sc.nextInt();

        System.out.print("Number 3: ");
        int n3 = sc.nextInt();

        int sum = n1 + n2 + n3;

        System.out.println("--- Final Message ---");
        System.out.println("Name: " + n);
        System.out.println("Age: " + a);
        System.out.println("Sum of your numbers: " + sum);
        if (a <= 18) {
            System.err.println("Your a teenager");
        } else {
            System.err.println("Your a adult");
        }

        sc.close();
    }
}