import java.util.*;

public class Intersection{
    
    public static void getIntersection(int a[], int b[]){
        HashSet <Integer>map=new HashSet<>();
        
        for(int i=0; i<a.length;i++){
            map.add(a[i]);
        }
        int count =0;
        for(int i=0; i<b.length;i++){
            if(map.contains(b[i])){
                System.out.println(b[i]);  //map.remove(b[i]); 
                count++;
            }
        }
        
        System.out.println(count);
    }
    
    
    public static void main(String [] args){
        
        int a[]={1,2,3,4};
        int b[]={2,3,4,5};
        
        getIntersection(a,b);
        
    }
}