public class assignment {
    public static void main(String[] args) {
        
        int a=5 ,b=5;
        int c=a++; //output is 5 because value is assigned before increment
        int d=++b; //output is 6 because value is assigned after increment
        System.out.println(c);
        System.out.println(d);
        
    }
}
