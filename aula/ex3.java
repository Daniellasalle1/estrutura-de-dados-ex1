package aula;

import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("escreva algo: ");
        int n = sc.nextInt();

        System.out.println(fatorial(n));





    }
    public static int fatorial(int n){
        if (n == 0) return 1;
        return n * fatorial(n - 1);
    }

}
