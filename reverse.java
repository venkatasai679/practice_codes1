import java.util.Scanner;
class reverse{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sample s=new sample();  
        System.err.println(s.fun1(n)); 
    }
}
class sample{
    int s=0;
    int fun1(int n){
        while(n>0){
            int r=n%10;
            s=s*10+r;
            n/=10;
        }
        return s;
    }
}