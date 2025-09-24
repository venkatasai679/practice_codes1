
import java.util.Scanner;

class display{
    int a=0,d=0,b=1,c;
    void fun(int n){
        for(int i=0;i<n;i++){
        if(d<=10){
            System.out.println(a);
            c=a+b;
            a=b;
            b=c;
            d++;
        }
    }
    }   
}
class fibonacci{
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int n=scan.nextInt();
        display dis =new display();
        dis.fun(n);
    }
}