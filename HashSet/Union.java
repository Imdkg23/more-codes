import java.util.*;

public class Union{
    
    public static void getUnion(int a[], int b[]){
        HashSet <Integer>map=new HashSet<>();
        
        for(int i=0; i<a.length;i++){
            map.add(a[i]);
        }
        
        for(int i=0; i<b.length;i++){
            map.add(b[i]);
        }
        
        for(int val : map){
            System.out.println(val);
        }
        
        System.out.println(map.size());
    }
    
    
    public static void main(String [] args){
        
        int a[]={1,2,3,4};
        int b[]={2,3,4,5};
        
        getUnion(a,b);
        
    }
}