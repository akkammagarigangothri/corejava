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
class G extends D{
	void show1() {
		System.out.println("Showing");
	}
}
public class heirarical {
	public static void main(String[] args) {
		E e=new E();
		e.run();
		F f=new F();
		f.run();
		f.dance();
	}
}
