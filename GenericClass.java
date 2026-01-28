package demo;
class Main1<T> {
    T obj;
    void add(T obj) {
        this.obj = obj;
    }
    T get() {
        return obj;
    }
}
public class GenericClass {
    public static void main(String[] args) {
        Main1<Integer> nn = new Main1<Integer>();
        nn.add(771);
        Main1<String> ss = new Main1<String>();
        ss.add("Generic Class");
        System.out.println("Member of My Generic Class<Integer>: " + nn.get());
        System.out.println("Member of My Generic Class<String>: " + ss.get());
    }
}
