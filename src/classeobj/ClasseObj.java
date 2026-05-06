package classeobj;

import java.util.Scanner;

public class ClasseObj {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Retangulo r = new Retangulo();
        Triangulo t = new Triangulo();
        Quadrado q = new Quadrado();
        
        System.out.println("***************Calculos Geometricos****************");
        System.out.println("Deseja acessar qual figura? \n(R)etangulo, (T)riangulo ou (Q)uadrado");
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
            
            case "Q":
                System.out.print("qual o lado do quadrado: ");
                q.lado = sc.nextDouble();
                
                System.out.println("A area do Quadrado é: "+ q.areaQuadrado());
                System.out.println("O perimetro do Quadrado é: "+ q.perimetroQuadrado());
                System.out.println("A diagonal do Quadrado é: "+ q.diagonalQuadrado());
                break;
            default:
                System.out.println("Resposta invalida");
        }
        
        sc.close();
       
    }
    
}
