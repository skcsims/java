package demo;

@FunctionalInterface
interface StringConcat {
    String concat(String s1, String s2);
}

public class LambdaStringConcat {
    public static void main(String[] args) {

        StringConcat sc = (s1, s2) -> s1 + s2;

        String result = sc.concat("Hello ", "World");
        System.out.println("Concatenated String: " + result);
    }
}
