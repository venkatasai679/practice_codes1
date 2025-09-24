
import java.util.Scanner;

class perfect_number{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        demo d=new demo();
        d.fun1(n);
    }
}
class demo{
    void fun1(int n){
        int s=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                s=s+i;
            }
        }
        if(s==n){
            System.err.println("perfect number");
        }
        else{
            System.err.println("not a perfect number");
        }
    }
}