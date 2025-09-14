import java.util.*;

public class Union {

    public static void getUnion(int a[],int b[]){

        HashMap<Integer,Integer>map=new HashMap<>();
        int n=a.length;
        for(int i=0; i<n;i++){
             map.put(a[i],1);
        }

        int m=b.length;
        for(int i=0; i<m;i++){
            map.put(b[i],1);
        }

        for(int val : map.keySet()){
            System.out.println(val);
        }
    }
    public static void main(String[] args) {
        int a[]={1,2,3,4};
        int b[]={2,3,4,5};
        getUnion(a, b);
    }
}
