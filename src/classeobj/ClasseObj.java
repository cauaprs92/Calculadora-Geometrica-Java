package classeobj;

import java.util.Scanner;

public class ClasseObj {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Retangulo r = new Retangulo();
        Triangulo t = new Triangulo();
        
        System.out.println("Calculos Geometricos \nDeseja acessar retangulo ou o triangulo? (R/T) ");
        String resposta = sc.nextLine();

        switch (resposta.toUpperCase()) {
            case "R":
                System.out.print("qual a altura do retangulo: ");
                r.altura = sc.nextDouble();
                System.out.print("qual o lado do retangulo: ");
                r.lado = sc.nextDouble();
                
                System.out.println("A area do Retangulo é: "+ r.area());
                System.out.println("O perimetro do Retangulo é: "+ r.perimetro());
                System.out.println("A diagonal do Retangulo é: "+ r.diagonal());
                break;
            case "T":
                System.out.print("qual a base do triangulo: ");
                t.base = sc.nextDouble();
                System.out.print("qual a altura do triangulo: ");
                t.altura = sc.nextDouble();
                System.out.println("O triangulo é reto? (S/N)");
                resposta = sc.next();

                System.out.println("A area do Triangulo é: "+ t.areaTriangulo());
                System.out.println("O perimetro do Triangulo é: "+ t.perimetroTriangulo());
                if(resposta.toUpperCase().equals("S")){
                    System.out.println("A hipotenusa do Triangulo é: "+ t.hipotenusaTriangulo());            
                    break;
                }else{
                    break;
                }
                
            default:
                System.out.println("Resposta invalida");
        }
        
        sc.close();
       
    }
    
}
