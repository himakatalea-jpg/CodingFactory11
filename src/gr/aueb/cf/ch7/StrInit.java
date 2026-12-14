package gr.aueb.cf.ch7;

public class StrInit {

    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String S2 = new String("Coding Factory"); // do not use


        System.out.println(s1);
        System.out.printf("%s\n" , s1);
        System.out.println("Length: " + s1.length());
    }
}
