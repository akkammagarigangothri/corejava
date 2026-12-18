package svpc;
import java.util.*;
public class map {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Anji");
		s.put(507, "Amma");
		s.put(103, "Mochi");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("priya"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
		}
	}
