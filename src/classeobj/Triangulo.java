package classeobj;

public class Triangulo {

    private double base;
    private double altura;

    public Triangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }
    public double areaTriangulo(){
        return (base * altura) / 2;
    }

    public double perimetroTriangulo(){
        return base + altura + Math.sqrt((base*base) + (altura*altura));
    }
    
    public double hipotenusaTriangulo(){
        return Math.sqrt((base*base) + (altura*altura));
    }
}
