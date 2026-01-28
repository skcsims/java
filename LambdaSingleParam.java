package demo;

interface Sayable {
public String say(String name);
}
public class LambdaSingleParam {
public static void main(String[] args) {

Sayable S1 = (name) -> {
return "Hello, " + name;
};
System.out.println(S1.say("Prince"));
Sayable S2 = (name) -> {
return "Prince your " + name;
};
System.out.println(S2.say("Roll No is: 127"));
}
}
