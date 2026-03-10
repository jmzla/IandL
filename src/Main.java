import java.util.ArrayList;
import java.util.Iterator;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(5);
        numbers.add(12);
        numbers.add(8);
        numbers.add(20);
        numbers.add(3);

        printAll(numbers);
        printWithIterator(numbers);
        printEven(numbers);
        printOdd(numbers);
        countNumbers(numbers);
        findMax(numbers);
        removeSmall(numbers);
        multiplyTwo(numbers);
        printAll(numbers);
        sumNumbers(numbers);
    }

    public static void printAll(ArrayList<Integer> list) {
        list.forEach(n -> System.out.println(n));
    }

    public static void printWithIterator(ArrayList<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    public static void printEven(ArrayList<Integer> list) {
        list.forEach(n -> {
            if (n % 2 == 0) {
                System.out.println(n);
            }
        });
    }

    public static void printOdd(ArrayList<Integer> list) {
        list.forEach(n -> {
            if (n % 2 != 0) {
                System.out.println(n);
            }
        });
    }

    public static void countNumbers(ArrayList<Integer> list) {
        int count = 0;
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            it.next();
            count++;
        }

        System.out.println("Count: " + count);
    }

    public static void findMax(ArrayList<Integer> list) {
        int max = list.get(0);
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            int n = it.next();
            if (n > max) {
                max = n;
            }
        }

        System.out.println("Max: " + max);
    }

    public static void removeSmall(ArrayList<Integer> list) {
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            if (it.next() < 10) {
                it.remove();
            }
        }
    }

    public static void multiplyTwo(ArrayList<Integer> list) {
        list.replaceAll(n -> n * 2);
    }

    public static void sumNumbers(ArrayList<Integer> list) {
        int sum = 0;
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            sum = sum + it.next();
        }

        System.out.println("Sum: " + sum);
    }

    public static void removeEven(ArrayList<Integer> list) {
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();
            }
        }
    }
}