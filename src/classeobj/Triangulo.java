package classeobj;

public class Triangulo {
    public double base;
    public double altura;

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
