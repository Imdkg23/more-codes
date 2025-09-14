public class Do{
    public static void main(String[] args) {
        int i=1;
        do{                     
            System.out.println(i);  // Atleast prints the output once even if condition is false
            i++;
        }
        while(i<=5);
    }
}