
import java.util.Scanner;
class display1{
    boolean ispalin(int n){
        int temp=n;
        int s=0;
        while(n>0){
            int r=n%10;
            s=s*10+r;
            n/=10;
        }
        return s==temp;
    }
}

class palindrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        display1 d=new display1();
        for(int i=1000;i<=2000;i++){
            if(d.ispalin(i)==true){
                System.out.println(i);
            }
        }
    }
}