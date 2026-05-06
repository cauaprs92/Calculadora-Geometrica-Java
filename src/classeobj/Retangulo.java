package classeobj;
import java.util.Scanner;

public class Retangulo {
   public double lado;
   public double altura;
   
   public double area(){
       return lado * altura;
   }
   
   public double perimetro(){
       return (lado*2) + (altura*2);
   }
   
   public double diagonal(){
       return Math.sqrt(lado*lado + altura*altura);
   }
}
