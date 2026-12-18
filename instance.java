package svpc;

public class instance {
	String college;
	int age;
	instance(String college,int age){
		this.college=college;
		this.age=age;
	}
	void display() {
		System.out.println(college);
		System.out.println(age);
	}
	public static void main(String[] args) {
		instance i=new instance("svpp",20);
		i.display();
	}
}
