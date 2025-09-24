
import java.util.Scanner;

class sample1{
    int max=Integer.MIN_VALUE;
    int value(int[] ar){
        for(int i=0;i<ar.length;i++){
            if(ar[i]>max){
                max=ar[i];
            }
        }
        return max;
    }
}
class largest_number{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] ar=new int[10];
        int x=Integer.MIN_VALUE;
        sample1 s=new sample1();
        for(int i=0;i<ar.length;i++){
            ar[i]=sc.nextInt();
        }
        for (int i = 0; i < ar.length; i++) {
            x=s.value(ar);      
        }
        System.err.println(x);
    }
}