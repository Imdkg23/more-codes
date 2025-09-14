import java.util.*;

public class Hashing {
    public static void main(String[] args) {
        
    
    HashMap<String, Integer>map=new HashMap<>();  //Initaializing a hashtable with the name map

    map.put("Hyderabad",500049);    //put is used to insert elements in hashtable
    map.put("Kolkata",712512);

    if(map.containsKey("Hyderabad")){
        System.out.println("present");
    }

    System.out.println(map);

    System.out.println(map.get("Hyderabad"));

    int arr[]={1,2,3,4,5};

    for(int val : arr ){
        System.out.println(val);
    }

    for(Map.Entry<String,Integer>e:map.entrySet()){
        System.out.println(e.getKey());
        System.out.println(e.getValue());
    }

    Set<String> keys=map.keySet();

    for(String key: keys){
        System.out.println(key+" "+map.get(key));
    }

    map.remove("Hyderabad");
    System.out.println(map);
    }
    
}
