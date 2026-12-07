public class TypeConversion {
    public static void main(String[] args) {

        int num = 100;
        double d = num;

        byte b = 10;
        long l = b;

        double price = 99.99;
        int wholePrice = (int) price;

        long bigNum = 500L;
        byte smallNum = (byte) bigNum;

        char letter = 'A';
        int ascii = letter;

        int code = 66;
        char nextLetter = (char) code;

        System.out.println("int to double: " + d);
        System.out.println("byte to long: " + l);
        System.out.println("double to int: " + wholePrice);
        System.out.println("long to byte: " + smallNum);
        System.out.println("char to int: " + ascii);
        System.out.println("int to char: " + nextLetter);
    }
}