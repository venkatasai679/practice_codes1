
import java.util.Scanner;

class gcd{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        demo1 d=new demo1();
        int m=sc.nextInt();
        int n=sc.nextInt();
        System.err.println(d.maxii(m, n)); 
    }
}
class demo1{
    int maxii(int m,int n){
        int max,min;
        if(m>n){
            max=m;
            min=n;
        }
        else{
            max=n;
            min=m;
        }
        for(int i=max;i>=1;i--){
            if(m%i==0 && n%i==0){
                return i;
            }
        }
        return 1;
    }
}