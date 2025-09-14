import java.util.*;



public class Majority {

    
    public static void getMajorityElt(int a[]){
        HashMap<Integer,Integer>map=new HashMap<>();


        for(int i=0;i<a.length;i++){

            if(map.containsKey(a[i])==false){
                map.put(a[i],1);
            }
            else{
                map.put(a[i],map.get(a[i])+1);
            }

        }

        for(int val :map.keySet()){
            // if(map.get(val)>a.length/3){   // to check the occurence of element n number of times
            //     System.out.println(val);

            if(map.get(val)==1){
                System.out.println(val); // to check the unique element
            

            }
        }
    }
    

    public static void main(String[] args) {
        int a[]={1,2,3,2,1,3,4,3};
        getMajorityElt(a);
    }
}
