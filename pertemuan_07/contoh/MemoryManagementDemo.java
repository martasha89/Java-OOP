public class MemoryManagementDemo {
    public static void main(String[] args) {
        System.out.println("=== A Typical Calling Sequence ===");
        int result = addNumbers(5, 10);
        System.out.println("Result: " + result);

        System.out.println("\n=== Call Frames - Simple Variables ===");
        simpleVariables();

        System.out.println("\n=== Call Frames - Reference Variables ===");
        referenceVariables();
    }

    // a. Typical Calling Sequence
    static int addNumbers(int a, int b) {
        int sum = a + b;
        return sum;
    }

    // b. Call Frames - Simple Variables (disimpan di stack)
    static void simpleVariables() {
        int x = 10;
        int y = 20;
        int z = x + y;
        System.out.println("x = " + x + ", y = " + y + ", z = " + z);
    }

    // c. Call Frames - Reference Variables (referensi di stack, objek/array di heap)
    static void referenceVariables() {
        int[] numbers = new int[3];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        for (int n : numbers) {
            System.out.println("Number: " + n);
        }

        Person person = new Person("Dina", 22);
        System.out.println(person);
    }
}
