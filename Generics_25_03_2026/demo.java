// package Generics_25_03_2026;

public class demo {
    public static void main(String[] args) {
        // upcasting  casting

        String s = "Hello World";
        Object o = s; // upcasting
        System.out.println(o);

        // downcasting
        Object o1 = 10;
        String s1= (String) o1; // downcasting

        System.out.println(s1);


    }
}
