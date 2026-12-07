import java.util.HashSet;

public class Exp58_1 {

	public static void main(String[] args) {
		HashSet<String> names=new HashSet<>();
		
		names.add("田中");
		names.add("鈴木");
		names.add("佐藤");
		names.add("鈴木");
		
		System.out.println(names.size());
		System.out.println(names);
		System.out.println();
		
		System.out.println(names.contains("田中"));
		System.out.println(names.contains("髙橋"));
		System.out.println();
		
		System.out.println(names.remove("田中"));
		System.out.println(names);
		System.out.println();
		
		System.out.println(names.add("髙橋"));
		System.out.println(names.add("鈴木"));
		System.out.println(names);
	}

}
