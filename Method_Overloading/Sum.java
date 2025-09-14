//Method overloading means having same name for differnt methods whith the condition that the parameters passed should be different

public class Sum{
    public static void main(String[] args) {
        int n=1;
        int m=2;

        double a=1.1;
        double b=1.0;

        int ab=1;
        int bc=2;
        int cd=3;

        Add obj=new Add();
        obj.add(n,m);
        obj.add(a,b);
        obj.add(ab,bc,cd);
    }
}

class Add{
   public void add(int x,int y){
        int sum=x+y;
        System.out.println(sum);
        
    }

    public void add(double x,double y){
        double sum=x+y;
        System.out.println(sum);
        
    }
    public void add(int x,int y,int z){
        int sum=x+y+z;
        System.out.println(sum);
        
    }
}