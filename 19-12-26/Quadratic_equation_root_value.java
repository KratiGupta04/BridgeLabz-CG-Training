import java.util.*;
public class Quadratic_equation_root_value{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float a=sc.nextInt();
        float b=sc.nextInt();
        float c=sc.nextInt();
        float d=(b*b)-(4*a*c);
        if(d>0){
            System.out.println("Discriminant: "+d+"| Nature: Two Real Roots");
            float r1=(float) ((-b-Math.sqrt(d))/(2*a));
            float r2=(float) ((-b+Math.sqrt(d))/(2*a));
            System.out.println("Root 1: "+r1+" | Root 2: "+r2 );
        }else if(d==0){
            System.out.println("Discriminant: "+d+"| Nature: One Repeated Root");
            float r1=(float) (-b-Math.sqrt(d)/(2*a));
            System.err.println("Root :" +r1);
        }else{
            System.out.println("Discriminant: "+d+"| Nature: No Real Roots");
        }
    }
}