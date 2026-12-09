public class JusRecursion {
            // recursion sample

    public static void sayHi(int x) {
        // base case - allows the recursion to stop
        if (x==0) {
            System.out.println("done");
        } else {
            System.out.println(" Hi");
            sayHi(--x);
        }
    }

    public static void countdown(int n) {
        if (n<=0) {
            System.out.println(" done executing");
            return;
        } else {
            System.out.print(" " +n);
            countdown(--n);
        }
    }

    public static int addBackwards(int v) {
        if (v == 0 || v == 1) {
            System.out.println(" done executing");
            return 0;
        } else {
            return v + addBackwards(v - 1);
        }
    }
    
    public static int multiply(int i) {
        if (i == 0 || i == 1) {
            System.out.println(" done executing");
            return 1;
        } else {
            return i * multiply(i - 1);
        }
    }
    
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        sayHi(5);
        System.out.println();
        countdown(5);
        System.out.println();
        System.out.println("Sum: " + addBackwards(5));
        System.out.println();
        System.out.println("Product: " + multiply(5));
        System.out.println();
        for (int x = 0; x < 15; x++) {
        System.out.print(" " + fibonacci(x));
    }
}
}


Possible Output:

 Hi
 Hi
 Hi
 Hi
 Hi
done

 5 4 3 2 1 done executing

 done executing
Sum: 14

 done executing
Product: 120

 0 1 1 2 3 5 8 13 21 34 55 89 144 233 377
[Program finished]
