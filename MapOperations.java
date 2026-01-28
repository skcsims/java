package demo;
import java.util.*;
public class MapOperations {
public static void main(String[] args) {
Map<Integer, String> map1 = new HashMap<Integer, String>();
map1.put(new Integer(1), "Prince");
map1.put(new Integer(2), "Anurag");
map1.put(new Integer(3), "Abhishek");
map1.put(new Integer(4), "Alok");
map1.put(new Integer(5), "Dheeraj");
map1.put(new Integer(6), "Ganesh");
System.out.println(map1);
map1.remove(new Integer(3));
System.out.println(map1);
System.out.println("Key 3 is present :"+map1.containsKey(3));
String val=(String)map1.get(4);
System.out.println("Value of specified key: "+val);
Map<Integer, String> map2 = new HashMap<Integer, String>();
map2.put(6, "Aman");
map2.put(7, "Satyam");
map2.put(8, "shivam");
map2.put(9, "Ujala");
map1.putAll(map2);
System.out.println(map1);
}
}
