package svpc;
interface Animal{
	void sound();
	void eat();
}
class dog implements Animal {
	public void sound() {
		System.out.println("dog barks");
	}
	public void eat() {
		System.out.println("dog eats biryani");
	}
}
public class Interface{
	public static void main(String[] args) {
		dog d=new dog();
		d.sound();
		d.eat();
	}
	
}
