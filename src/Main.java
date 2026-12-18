// Task 1
//import java.util.Scanner;
//
//public class Main {
//
//    public static int digitSum(int n, int base, int[] calls) {
//        calls[0]++;
//
//        if (n == 0) {
//            return 0;
//        }
//
//        return (n % base) + digitSum(n / base, base, calls);
//    }
//
//    public static void main(String[] args) {
//        System.out.println("Enter the number: ");
//        Scanner sc = new Scanner(System.in);
//
//        int number = sc.nextInt();
//
//        int[] calls = {0};
//
//        System.out.println("The result in base 10 is " +
//                digitSum(number, 10, calls));
//        System.out.println("Function calls: " + calls[0]);
//
//        calls[0] = 0;
//
//        System.out.println("The result in base 2 is " +
//                digitSum(number, 2, calls));
//        System.out.println("Function calls: " + calls[0]);
//
//        sc.close();
//    }
//}

// Task 2
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void readArray(int[] arr, int index, Scanner sc) {
//        if (index == arr.length) {
//            return;
//        }
//
//        arr[index] = sc.nextInt();
//        readArray(arr, index + 1, sc);
//    }
//
//    public static int findMax(int[] arr, int index, int[] calls) {
//        calls[0]++;
//
//        if (index == arr.length - 1) {
//            return arr[index];
//        }
//
//        int max = findMax(arr, index + 1, calls);
//
//        if (arr[index] > max) {
//            return arr[index];
//        }
//
//        return max;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter the array size: ");
//        int n = sc.nextInt();
//
//        if (n <= 0) {
//            System.out.println("Array must not be empty");
//            sc.close();
//            return;
//        }
//
//        int[] arr = new int[n];
//
//        System.out.println("Enter the array elements: ");
//        readArray(arr, 0, sc);
//
//        int[] calls = {0};
//
//        int result = findMax(arr, 0, calls);
//
//        System.out.println("The maximum is " + result);
//        System.out.println("Function calls: " + calls[0]);
//
//        sc.close();
//    }
//}

// Task 3
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static long power1(long a, int n, long m, int[] calls) {
//        calls[0]++;
//
//        if (n == 0) {
//            return 1 % m;
//        }
//
//        return (a * power1(a, n - 1, m, calls)) % m;
//    }
//
//    public static long power2(long a, int n, long m, int[] calls) {
//        calls[0]++;
//
//        if (n == 0) {
//            return 1 % m;
//        }
//
//        long half = power2(a, n / 2, m, calls);
//        long result = (half * half) % m;
//
//        if (n % 2 == 1) {
//            result = (result * a) % m;
//        }
//
//        return result;
//    }
//
//    public static void testCalls(int[] values, int index) {
//        if (index == values.length) {
//            return;
//        }
//
//        int n = values[index];
//
//        int[] calls1 = {0};
//        int[] calls2 = {0};
//
//        power1(3, n, 1000, calls1);
//        power2(3, n, 1000, calls2);
//
//        System.out.println("n = " + n);
//        System.out.println("First function calls: " + calls1[0]);
//        System.out.println("Second function calls: " + calls2[0]);
//        System.out.println();
//
//        testCalls(values, index + 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter a, n and m: ");
//
//        long a = sc.nextLong();
//        int n = sc.nextInt();
//        long m = sc.nextLong();
//
//        int[] calls1 = {0};
//        int[] calls2 = {0};
//
//        long result1 = power1(a, n, m, calls1);
//        long result2 = power2(a, n, m, calls2);
//
//        System.out.println("First result: " + result1);
//        System.out.println("First function calls: " + calls1[0]);
//
//        System.out.println("Second result: " + result2);
//        System.out.println("Second function calls: " + calls2[0]);
//
//        System.out.println();
//        System.out.println("Enter your x: ");
//
//        int x = sc.nextInt();
//
//        int[] calls = {0};
//
//        System.out.println("3^x mod 1000 = " +
//                power2(3, x, 1000, calls));
//
//        System.out.println();
//        System.out.println("Call measurements:");
//
//        int[] values = {10, 100, 1000};
//        testCalls(values, 0);
//
//        sc.close();
//    }
//}

// Task 4
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static long calculateG(int n, long p, long q, int[] calls) {
//        calls[0]++;
//
//        if (n == 0) {
//            return p;
//        }
//
//        if (n == 1) {
//            return q;
//        }
//
//        return calculateG(n - 1, p, q, calls) +
//                calculateG(n - 2, p, q, calls);
//    }
//
//    public static void testCalls(int[] values, int index) {
//        if (index == values.length) {
//            return;
//        }
//
//        int n = values[index];
//
//        int[] calls = {0};
//
//        calculateG(n, 0, 1, calls);
//
//        System.out.println("n = " + n);
//        System.out.println("Function calls: " + calls[0]);
//        System.out.println();
//
//        testCalls(values, index + 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter p, q and n: ");
//
//        long p = sc.nextLong();
//        long q = sc.nextLong();
//        int n = sc.nextInt();
//
//        int[] calls = {0};
//
//        long result = calculateG(n, p, q, calls);
//
//        System.out.println("G(" + n + ") = " + result);
//        System.out.println("Function calls: " + calls[0]);
//
//        System.out.println();
//
//        int[] calls1 = {0};
//        long result1 = calculateG(20, 0, 1, calls1);
//
//        System.out.println("G(20) for p=0, q=1: " + result1);
//
//        int[] calls2 = {0};
//        long result2 = calculateG(20, 2, 5, calls2);
//
//        System.out.println("G(20) for p=2, q=5: " + result2);
//
//        System.out.println();
//
//        System.out.println("Call measurements:");
//
//        int[] values = {5, 10, 15, 20};
//        testCalls(values, 0);
//
//        sc.close();
//    }
//}

// Task 6

//import java.util.Scanner;
//
//public class Main {
//
//    public static void hanoi(int n, char from, char aux, char to,
//                             int[] calls, int[] moves, boolean showMoves) {
//        calls[0]++;
//
//        if (n == 0) {
//            return;
//        }
//
//        hanoi(n - 1, from, to, aux, calls, moves, showMoves);
//
//        moves[0]++;
//
//        if (showMoves) {
//            System.out.println("disk " + n + ": " + from + " -> " + to);
//        }
//
//        hanoi(n - 1, aux, from, to, calls, moves, showMoves);
//    }
//
//    public static void testMoves(int n) {
//        if (n > 6) {
//            return;
//        }
//
//        int[] calls = {0};
//        int[] moves = {0};
//
//        hanoi(n, 'A', 'B', 'C', calls, moves, false);
//
//        System.out.println("n = " + n +
//                ", moves = " + moves[0]);
//
//        testMoves(n + 1);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter number of disks: ");
//        int n = sc.nextInt();
//
//        if (n < 0) {
//            System.out.println("Number of disks cannot be negative");
//            sc.close();
//            return;
//        }
//
//        int[] calls = {0};
//        int[] moves = {0};
//
//        System.out.println("\n MOVES ");
//
//        hanoi(n, 'A', 'B', 'C', calls, moves, true);
//
//        System.out.println("\nTotal moves: " + moves[0]);
//        System.out.println("Function calls: " + calls[0]);
//
//        System.out.println("\n MOVE MEASUREMENTS ");
//
//        testMoves(1);
//
//        sc.close();
//    }
//}

// Task 7
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void generatePartitions(int remaining, int candidate,
//                                          String current, int[] calls) {
//        calls[0]++;
//
//        if (remaining == 0) {
//            System.out.println(current);
//            return;
//        }
//
//        if (candidate == 0) {
//            return;
//        }
//
//        String next = current.isEmpty()
//                ? String.valueOf(candidate)
//                : current + " + " + candidate;
//
//        generatePartitions(
//                remaining - candidate,
//                Math.min(candidate, remaining - candidate),
//                next, calls
//        );
//
//        generatePartitions(
//                remaining,
//                candidate - 1,
//                current, calls
//        );
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter n: ");
//        int n = sc.nextInt();
//
//        if (n <= 0) {
//            System.out.println("n must be positive");
//            sc.close();
//            return;
//        }
//
//        int[] calls = {0};
//
//
//        generatePartitions(n, n, "", calls);
//
//        System.out.println("\nFunction calls: " + calls[0]);
//
//        sc.close();
//    }
//}
