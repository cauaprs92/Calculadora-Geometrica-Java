package classeobj;

public class Retangulo {

   private double lado;
   private double altura;
   
   public Retangulo(double lado, double altura){
        this.lado = lado;
        this.altura = altura;
   }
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
