package svpc;
class D{
	void run() {
		System.out.println("running");
	}
}
class E extends D{
	void Stop() {
		System.out.println("Stopping");
	}
}
class F extends D{
	void dance() {
		System.out.println("dancing");
	}
}
public class multilevel {
	public static void main(String[] args) {
		F c=new F();
		c.run();
		c.dance();
		
	}
}
