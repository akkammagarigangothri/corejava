package svpc;
class Animal{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal{
	void sound() {
		System.out.println("cat meows");
	}
}
public class polyruntime {
	public static void main(String[] args) {
		Animal a;
		a=new Dog();
		a.sound();
		a=new Cat();
		a.sound();
		a=new Animal();
		a.sound();
	}
}
