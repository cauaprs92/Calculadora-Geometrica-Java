package classeobj;

import java.util.Scanner;

public class ClasseObj {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("***************Calculos Geometricos****************");
        System.out.println("Deseja acessar qual figura? \n(R)etangulo, (T)riangulo, (Q)uadrado ou (C)irculo");
        String resposta = sc.nextLine();

        switch (resposta.toUpperCase()) {
            case "R":
                System.out.print("qual a altura do retangulo: ");
                double ar = sc.nextDouble();
                System.out.print("qual o lado do retangulo: ");
                double lr = sc.nextDouble();
                Retangulo r = new Retangulo(lr, ar);
                
                System.out.println("A area do Retangulo é: "+ r.areaRetangulo());
                System.out.println("O perimetro do Retangulo é: "+ r.perimetroRetangulo());
                System.out.println("A diagonal do Retangulo é: "+ r.diagonalRetangulo());
                break;
            case "T":
                System.out.print("qual a base do triangulo: ");
                double bt = sc.nextDouble();
                System.out.print("qual a altura do triangulo: ");
                double at = sc.nextDouble();
                System.out.println("O triangulo é reto? (S/N)");
                resposta = sc.next();
                Triangulo t = new Triangulo(bt, at);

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
                double q = sc.nextDouble();
                Quadrado a = new Quadrado(q);

                System.out.println("A area do Quadrado é: "+ a.areaQuadrado());
                System.out.println("O perimetro do Quadrado é: "+ a.perimetroQuadrado());
                System.out.println("A diagonal do Quadrado é: "+ a.diagonalQuadrado());
                break;
            case "C":
                System.out.print("qual o raio do circulo: ");
                double c = sc.nextDouble();
                Circulo b = new Circulo(c);

                System.out.println("A area do Circulo é: "+ b.areaCirculo());
                System.out.println("O perimetro do Circulo é: "+ b.perimetroCirculo());
                break;
            default:
                System.out.println("Resposta invalida");
        }
        
        sc.close();
       
    }
    
}
