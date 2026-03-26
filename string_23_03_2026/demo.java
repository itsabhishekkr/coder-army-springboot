package string_23_03_2026;
public class demo {
    public static void main(String[] args) {
        String st = "Hello World";
        st.concat("my name is abhishek");


        // // Literal 
        // String st1= "hello";
        // String st2="hello";
        // System.out.println(st1==st2); // true

        // String st3 = new String("hello"); // using new literal
        // String st4 = new String("hello");
        // System.out.println(st3==st4); // false
        // System.out.println(st);


        // only compile time constant create on string pool
        // Runtime constant string go to heap memory
        // String s1="java";
        // String s2="ja"+"va";
        // System.out.println(s1==s2); // true

        // String s3="Hello";
        // String s4=s3+"World"; // runtime go to heap memory
        // String s5="HelloWorld";
        // System.out.println(s3==s4); // false
        // System.out.println(s4==s5); // false


        // String s6="Hello";
        // String s7=s6;
        // System.out.println(s6==s7); // true


        // String s8="Hello"; 
        // s8="World";
        // System.out.println(s8); // World
        // // Hello and world bothe store in String pool

        String s9="Hello";// store in String pool
        String s10=new String("Hello"); // store in heap memory
        System.out.println(s9==s10); // false

    }
}