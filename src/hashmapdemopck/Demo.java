package hashmapdemopck;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer,String> map = new HashMap<>();
		map.put(1, "Bhavna");
		map.put(2, "Rohit");
		map.put(5, "Ajay");
		map.put(3, "Ramesh");
		map.put(4, "Suresh");
		
		System.out.println("HashMap: " + map);

		String studentName = map.get(3);
		System.out.println("Student with ID 3: " + studentName);
 	
		
		map.get(6); // This will return null since key 6 does not exist in the map
		System.out.println("Student with ID 6: " + map.get(6)); // This will print "Student with ID 6: null"
		
		map.containsKey(6);
		System.out.println("Does the map contain key 6? " + map.containsKey(6)); // This will print "Does the map contain key 6? false"
		map.containsKey(1);
		System.out.println("Does the map contain key 1? " + map.containsKey(1)); // This will print "Does the map contain key 1? true"
	
	  System.out.println(map.containsValue("Rohit")); // This will print "true" since the value "Rohit" exists in the map
	
	 //loop through the map and print all key-value pairs
	  
	   Set<Integer> keys= map.keySet();
	   for(Integer key: keys) {
		   System.out.println("Key: " + key + ", Value: " + map.get(key));
	   }
	   
	   System.out.println();
	   
	   map.entrySet().forEach(entry -> {
		   System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
	   });
	
	   System.out.println();
	   Set<Map.Entry<Integer, String>> entries=map.entrySet();
	   for(Map.Entry<Integer, String> entry: entries) {
		   System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
	   }
	}

}
