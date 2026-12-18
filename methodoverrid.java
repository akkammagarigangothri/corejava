package svpc;
class parent{
	void display() {
		System.out.println("Ganga is a good girl");
	}
}
class Child extends parent{
	void show1() {
		System.out.println("Ganga is daughter of anji");
	}
}
class Child1 extends parent{
	void show2() {
		System.out.println("ganga");
	}
}
public class methodoverrid {
	public static void main(String[] args) {
		Child1 c=new Child1();
		c.display();
		c.show2();
		Child c1=new Child();
		c1.display();
		c1.show1();
	}
}
