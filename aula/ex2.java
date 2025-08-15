package aula;
import java.util.Scanner;
import aula.ex3;


public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("escreva algo: ");
        String s = sc.nextLine();

        System.out.println(inverter(s));





    }
    public static String inverter(String s){
        if (s.length() <= 1 ) return s;
        return s.charAt(s.length() - 1) +  inverter(s.substring(0, s.length() - 1));
    }

}
