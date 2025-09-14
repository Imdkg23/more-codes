package basics;
public class typeConv {
    public static void main(String[] args) {
        int a=24;
        float b=6.5f;
        byte c=127;
        a=c;
        c=(byte)b;   //Explicit type conversion (type casting)

        byte d=30;
        byte e=10;

        int r= d*e;   // Type promotion

        System.out.println(r);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);


    }
}
