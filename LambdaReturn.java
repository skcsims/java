package demo;
import java.util.stream.LongStream;
public class LambdaReturn {
public static long factorialStreams(long n) {
return LongStream.rangeClosed(2, n)
.reduce(1, (long x, long y) -> x * y);
}
public static void main(String[] args) {

long n = 5;
long fact = factorialStreams(n);
System.out.println("The factorial of " + n + " is: " + fact);
}
}
