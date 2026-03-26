// package string_24_03_2026;

public class Method {
    public static void main(String[] args) {

        // //length // Emptiness // Blankness
        // String s1 = new String("   ");
        // System.out.println(s1); // "    "
        // System.out.println(s1.isEmpty()); // false
        // System.out.println(s1.isBlank()); // true
        // System.out.println(s1.length()); // 3

        // char at index
        // String s2 = new String("Abhishek");
        // System.out.println(s2.charAt(0)); // A


        // char[] charArray = s2.toCharArray();   //{'A', 'b', 'h', 'i', 's', 'h', 'e', 'k'}
        // for (char c : charArray) {
        //     System.out.print(c + " "); // A b h i s h e k
        // }
        // System.out.println();
        // // change the value of char array
        // charArray[0] = 'Z';

       
        // for (char c : charArray) {
        //     System.out.print(c + " "); // Z b h i s h e k
        // }
        // System.out.println();

        // System.out.println(s2); // Abhishek

        // String s3 = new String("abhishek");

        // System.out.println(s2.equals(s3)); // true
        // System.out.println(s1==s2); // false

        // System.out.println(s2.equalsIgnoreCase(s3)); // true

        // // comparing 
        // String s1= new String("abc");
        // String s2= new String("abg");
        // System.out.println(s1.compareTo(s2)); // -4


        // // contains
        // String s3 = new String("Hello World");
        // System.out.println(s3.contains("Wor")); // true

        // // index of
        // System.out.println(s3.indexOf("o")); // 4
        // System.out.println(s3.indexOf("llo")); // 2

        // System.out.println(s3.lastIndexOf("o")); // 7

        // // substring
        // System.out.println(s3.substring(4, 9)); // o Wor

        // System.out.println(s3.substring(4)); // o World

        // System.out.println(s3.toUpperCase()); // HELLO WORLD

        // System.out.println(s3.toLowerCase()); // hello world


        // String s4= "   Hello World   ";
        // System.out.println(s4.trim()); // Hello World
        // System.out.println(s4.strip()); // Hello World

        // String s = "\u00A0Hello World\u00A0";

        // System.out.println(s.trim());   // ❌ may NOT remove it
        // System.out.println(s.strip());  // ✅ removes properly

        // System.out.println(s4.repeat(3)); //   Hello World   Hello World   Hello World


        // String s5 = "Hello World";
        // String s6 = s5.replace("Hello" ,"Hi");
        // System.out.println(s6); // Hello World


        // String s3= "Aditya , Rohan , Abhishek";
        // String[] names = s3.split(", ");

        // for (String name : names) {
        //     System.out.println(name);
        // }
    
        // System.out.println(String.join(" | ", "Aditya", "Rohan", "Abhishek")); 


        // // conversion
        // System.out.println(String.valueOf(123)); // "123"


        // byte[] byteArray = s3.getBytes();
        // for (byte b : byteArray) {
        //     System.out.print(b + " "); // 65 100 105 116 121 97 32 44 32 82 111 104 97 110 32 44 32 65 98 104 105 115 104 101 107
        // }


        // // advance --> intern(), format()
        // String s4 = new String("Hello");

        // String s5 = s4;
        // System.out.println(s4==s5); // true      // strig pool -> "Hello"  //  s4 -> "Hello"(inside heap) <- s5



        // String s6 = new String("Hello");

        // String s7 = s6.intern();
        // System.out.println(s6==s7); // false      // strig pool -> "Hello" <- s7  //  s6 -> "Hello"(inside heap) 
        

        // format
        String name = "Abhishek";
        int age = 25;
        System.out.println("My name is " + name + " and I am " + age + " years old."); // My name is Abhishek and I am 25 years old. 
        
        
        System.out.println(String.format("My name is %s and I am %s years old.", name, age)); // My name is Abhishek and I am 25 years old.
    }
}
