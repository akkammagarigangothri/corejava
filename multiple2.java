package svpc;
interface father{
	void display1();
}
interface mother{
	void display2();
}
class Mychild implements father, mother{
	public void display1() {
		System.out.println("Ganga");
	}
	public void display2() {
		System.out.println("Chinni");
	}
}
public class multiple2 {
	public static void main(String[] args) {
		Mychild c=new Mychild();
		c.display1();
		c.display2();
	}
}
