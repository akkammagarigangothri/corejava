package svpc;
class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void stop() {
		System.out.println("Stopping");
	}
}
public class inheritence {
	public static void main(String[] args) {
		B b=new B();
		b.run();
		b.stop();
	}
}
