package classeobj;

import java.util.Scanner;

public class ClasseObj {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Retangulo r = new Retangulo();
        
        System.out.print("qual a altura do retangulo?");
        r.altura = sc.nextDouble();
        
        System.out.print("qual o lado do retangulo?");
        r.lado = sc.nextDouble();
        
        System.out.println("A area do Retangulo é: "+ r.area());
        System.out.println("O perimetro do Retangulo é: "+ r.perimetro());
        System.out.println("A diagonal do Retangulo é: "+ r.diagonal());
       
    }
    
}
