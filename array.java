package svpc;
import java.util.ArrayList;
	public class array{
		public static void main(String[] args) {
			ArrayList<String> S=new ArrayList<>();
			S.add("Chinnu");
			S.add("renu");
			S.add("ganga");
			System.out.println(S);
			System.out.println(S.get(2));
			S.set(0,"ani");
			System.out.println("student"+S);
			S.remove("renu");
			System.out.println("is ganga present"+ S.contains("ganga"));
			System.out.println("size"+ S.size());
			}
		}