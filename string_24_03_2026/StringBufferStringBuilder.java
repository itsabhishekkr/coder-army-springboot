// package string_24_03_2026;

public class StringBufferStringBuilder {
    public static void main(String[] args) {
        // StringBuilder thread safe nahi hai but StringBuffer thread safe hai
        
        StringBuilder stb = new StringBuilder("Hello World");

        stb.append(" my name is abhishek");
        System.out.println(stb); // Hello World my name is abhishek
        stb.insert(2, "Java ");
        System.out.println(stb); //HeJava llo World my name is abhishek


        stb.delete(2, 7);
        System.out.println(stb); // Hello Java my name is abhishek

        stb.deleteCharAt(2);
        System.out.println(stb); // HeJava my name is abhishek


        stb.replace(1,3, "AB");
        System.out.println(stb); // HABJava my name is abhishek

        System.out.println(stb.reverse()); // kehsihba em anm yavaJBABH

        System.out.println(stb.charAt(0));

        // stb.setCharAt(0, 'Z');
        System.out.println(stb.length()); // kehsihba em anm yavaJBABH
        System.out.println(stb.capacity()); // 34


    }
    
}
