import java.util.Scanner;
class array_swap{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] ar=new int[10];
        demo2 d=new demo2();
        for(int i=0;i<ar.length;i++){
            ar[i]=sc.nextInt();
        }
        ar=d.samp(ar);
        for (int idx = 0; idx < ar.length; idx++) {
            System.err.println(ar[idx]); 
        }
    }
}
class demo2{
    int[] samp(int[] ar){
        for(int i=0;i<ar.length/2;i++){
        int temp=ar[i];
        ar[i]=ar[i+5];
        ar[i+5]=temp;
    }
    return ar;
    }
}