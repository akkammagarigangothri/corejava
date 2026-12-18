package svpc;
import java.util.*;
public class set {
	public static void main(String[] args) {
		 Set<String> name=new HashSet<>();
		 name.add("Anji");
		 name.add("Renu");
		 name.add("Ganga");
		 System.out.println(name);
		 System.out.println(name.contains("Anji"));
		 name.remove("Ganga");
		 System.out.println(name);
		 name.clear();
		 System.out.println(name);
		 System.out.println(name.isEmpty());
		 name.add("Moksha");
		 System.out.println(name);
	}
}
