package classeobj;

public class Circulo {
    private double raio;
    double pi = 3.14159265;

    public Circulo(double raio){
        this.raio = raio;
    }
    public double areaCirculo(){
        return raio * raio * pi;
    }
    public double perimetroCirculo(){
        return 2 * pi * raio;
    }
}
