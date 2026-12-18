package svpc;
class Student{
	private String name;
	private int age;
	private int roll;
	Student(String name,int age,int roll){
		this.name=name;
		this.age=age;
		this.roll=roll;
	}
	String getname() {
		return name;
	}
	int getage() {
		return age;
	}
	int getroll() {
		return roll;
	}
}
public class encapsulation {
	public static void main(String[] args) {
		Student s=new Student("Ganga",20,507);
		String f=s.getname();
		int a=s.getage();
		int r=s.getroll();
		System.out.println(f);
		System.out.println(a);
		System.out.println(r);  
		
	}
}
