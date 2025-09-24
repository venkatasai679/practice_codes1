class power{
    public static void main(String[] args) {
        int x=Integer.parseInt(args[0]);
        int y=Integer.parseInt(args[1]);
        int p=1;
        // System.err.println((int)Math.pow(x,y));
        for(int i=0;i<y;i++){
            p=p*x;
        }
        System.err.println(p);
    }
}