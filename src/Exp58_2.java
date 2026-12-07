import java.util.HashSet;
import java.util.TreeSet;

public class Exp58_2 {

	public static void main(String[] args) {
		HashSet<Integer> numbers = new HashSet<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);

		System.out.println(numbers);
		System.out.println();

		TreeSet<Integer> numbers2 = new TreeSet<>();

		numbers2.add(10);
		numbers2.add(20);
		numbers2.add(30);
		numbers2.add(40);
		System.out.println(numbers2);

		numbers2.add(50);
		numbers2.add(60);
		numbers2.add(70);
		numbers2.add(80);
		numbers2.add(90);
		System.out.println(numbers2);
		System.out.println();

		System.out.println("最小の値：" + numbers2.first());
		System.out.println("最大の値：" + numbers2.last());
		System.out.println("60 より大きい最小の値：" + numbers2.higher(60));
		System.out.println("60 以上の最小の値：" + numbers2.ceiling(60));
		System.out.println("61 以上の最小の値：" + numbers2.ceiling(61));
		System.out.println();
		
		System.out.println("40より小さい最大の値："+numbers2.lower(40));
		System.out.println("40以下の最大の値："+numbers2.floor(40));
		System.out.println("39以下の最大の値："+numbers2.floor(39));
	}

}
