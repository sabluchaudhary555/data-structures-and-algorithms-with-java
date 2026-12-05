public class Variables {

    static String courseName = "Java DSA";
    final int MAX_MARKS = 100;
    String studentName = "Rahul";

    public static void main(String[] args) {

        boolean isJavaFun = true;
        byte age = 22;
        short year = 2026;
        int population = 2000000;
        long distance = 123456789L;
        float price = 19.99f;
        double pi = 3.14159;
        char grade = 'A';

        String greeting = "Hello";
        int[] numbers = {10, 20, 30};



        Variables obj = new Variables();

        System.out.println("=== Variables ===");
        System.out.println("Static: " + courseName);
        System.out.println("Instance: " + obj.studentName);
        System.out.println("Final: " + obj.MAX_MARKS);

        System.out.println("\n=== Primitive Data Types ===");
        System.out.println("boolean: " + isJavaFun);
        System.out.println("byte: " + age);
        System.out.println("short: " + year);
        System.out.println("int: " + population);
        System.out.println("long: " + distance);
        System.out.println("float: " + price);
        System.out.println("double: " + pi);
        System.out.println("char: " + grade);

        System.out.println("\n=== Non-Primitive Types ===");
        System.out.println("String: " + greeting);
        System.out.println("Array first element: " + numbers[0]);


    }
}