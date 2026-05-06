package classeobj;

public class Quadrado {
    public double lado;

    public double areaQuadrado(){
        return lado * lado;
    }

    public double perimetroQuadrado(){
        return lado * 4;
    }

    public double diagonalQuadrado(){
        return Math.sqrt((lado*lado) + (lado*lado));
    }
}
