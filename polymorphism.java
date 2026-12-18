package svpc;
class datatypes{
	void add(int a,int b) {
		System.out.println(a+b);
	}
	void add(float a,float b) {
		System.out.println(a+b);
	}
	void add(String a) {
		System.out.println(a);
	}
}
public class polymorphism {
	public static void main(String[] args) {
		datatypes d=new datatypes();
		d.add(10,20);
		d.add(10,60f);
		d.add("Ganga");
	}
}

