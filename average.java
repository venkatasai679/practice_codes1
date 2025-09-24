class average{
    public static void main(String[] args) {
        demo d=new demo();
        int[] ar=new int[args.length];
        for(int i=0;i<args.length;i++){
            ar[i]=Integer.parseInt(args[i]);
        }
        System.err.println(d.summation(ar));
    }
}
class demo{
    double summation(int ...n){
        int s=0;
        if(n.length==0){
            return 0;
        }
        for(int i:n){
            s=s+i;
        }
        return (double)s/n.length;
    }
}