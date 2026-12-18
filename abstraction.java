package svpc;
abstract class Animal{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal{
	void sound() {
		System.out.println("cat meows");
	}
}
public class abstraction {
	public static void main(String[] args) {
		cat c=new cat();
		c.sound();
		dog a=new dog();
		a.sound();
		a.eat();
	}
}
