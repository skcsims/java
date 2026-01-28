package demo;
import java.util.Arrays;
import java.util.List;
public class Lowerbound {
public static void main(String[]args) {
List<Integer>list1=Arrays.asList(5,4,3,2,1);
superClass(list1);
List<Number>list2=Arrays.asList(4,5,12,74,41);
superClass(list2);
}
public static void superClass(List<?super Integer>list) {
System.out.println(list);
}
}
