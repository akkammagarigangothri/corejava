package svpc;

public class global {
	String name;
	global(String name){
		this.name=name;
	}
	void display() {
		System.out.println(name);
	}
	public static void main(String[] args) {
		global g=new global("Ganga");
		g.display();
	}
}
