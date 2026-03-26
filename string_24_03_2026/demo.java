// package string_24_03_2026;

public class demo {
    public static void main(String[] args) {
        String s1 = new String();
        System.out.println(s1); // empty string
        String s2 = new String("Hello");
        System.out.println(s2); // Hello
        String s3= "Abhishek kumar";
        String s4 = new String(s3);
        System.out.println(s4); // Abhishek kumar

        // char array to string
        char[] charArray = {'H', 'e', 'l', 'l', 'o'};
        String s5 = new String(charArray);
        System.out.println(s5); // Hello

        // char array with offset and length
        String s6 = new String(charArray, 2, 3);
        System.out.println(s6); // llo
        // byte array to string
        byte[] byteArray = {72, 101, 108, 108, 111};
        String s7 = new String(byteArray);
        System.out.println(s7); // Hello


        // String bulider // StringBuffer

        StringBuilder sb = new StringBuilder("Abhishek");
        String s8 = new String(sb);
        System.out.println(s8); // Abhishek


    }
}
