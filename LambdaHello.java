package demo;

public class LambdaHello {
	// Functional interface
	interface Hello {
	void hello();
	}
	public static void main(String[] args) {
	Hello obj = () -> System.out.println("Hello World");
	obj.hello();
	}
	}
