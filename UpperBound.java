package demo;
import java.util.*;

public class UpperBound<T> {
private static Number sum(List<? extends Number>numbers) {
double a=0.0;

for(Number n:numbers)
a+=n.doubleValue();
return a;
}
public static void main(String[] args) {
List<Integer>list1=Arrays.asList(5,4,3,2,1);
System.out.println(sum(list1));
List<Double>list2=Arrays.asList(4.2,8.5,5.5,77.7,4.1);
System.out.println(sum(list2));

}
}
