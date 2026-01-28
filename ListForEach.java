package demo;

import java.util.*;

public class ListForEach {

public static void main(String args[]) {

ArrayList<String> list = new ArrayList<String>();

list.add("hello");
list.add("dear");
list.add("root");

System.out.println("ArrayList:" + list);

for(String s:list){
System.out.println(s);
} 
}
}
