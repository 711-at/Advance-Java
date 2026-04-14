interface Area{
    double PI = 3.14;
    double getArea();
}
class Circle implements Area{
    double r;
    public Circle(double r){
        this.r=r;
    }
    public double getArea(){
        double result = PI*r*r;
        return result;
    }
}
public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(14.5);
        System.out.println("Area = " + c.getArea());
        Area a = new Area() {
            public double getArea(){
                int l = 5 ; int  b = 4;
                return l*b;
            }

        };
        System.out.println("Area of Rectangle =" + a.getArea());
    }
    



}
