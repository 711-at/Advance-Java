import java.util.*;
class Sum{
int n1, n2;
Sum(int n1 , int n2){
    this.n1=n1;
    this.n2=n2;
}
void getSum(){
    int s = n1+n2;
System.out.println("Sum of given number is:" +s);
}
}
class Multiply{
    void multiply(int n1 , int n2){
        int m = n1*n2;
        System.out.println("Multiplication of given number is:" +m);
    }

}
public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter two number:");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        Sum s1 = new Sum(n1 , n2);
        s1.getSum();
        Multiply m1= new Multiply();
        m1.multiply(n1,n2);
        
    }
}
