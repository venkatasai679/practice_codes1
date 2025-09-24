import java.util.Scanner;
class highest_factor{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        display2 d=new display2();
        System.err.println(d.high(n));
        
    }
}
class display2{
    int max=1;
    int high(int n){
        for(int i=1;i<n;i++){
            if(n%i==0 && i>max){
                max=i;
            }
        }
        return max;
    }
}