package svpc;

public class methodoverload {
	static void dog() {
		System.out.println("hello");
	}
	static void dog(int a,int b) {
		System.out.println("bye");
	}
	static void dog(int c,float b) {
		System.out.println("hi");
	}
	public static void main(String[] args) {
		dog();
		dog(10,20);
		dog(10,20f);
	}
}
