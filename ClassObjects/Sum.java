public class Sum{
    public static void main(String[] args) {
        int n=1;
        int m=2;
        Add obj=new Add();
        obj.add(n,m);
    }
}

class Add{
    int add(int x,int y){
        int sum=x+y;
        System.out.println(sum);
        return 0;
    }
}