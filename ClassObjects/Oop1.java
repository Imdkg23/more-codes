class Pen{
    int price;
    String color;
    public void print(){
        System.out.println(this.color);  // this takes the reference of current
        System.out.println(this.price); // object and fetches its value
    }
}
public class Oop1{
    public static void main(String[] args) {
        Pen pen1= new Pen();
        Pen pen2= new Pen();
        pen1.color="red";
        pen1.price=15;
        pen1.print();
    
        pen2.color="blue";
        pen2.price=15;
        pen2.print();
    }
}