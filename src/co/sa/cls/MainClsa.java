package co.sa.cls;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import co.sa.dbs.DbHelper;
import co.sa.mods.AddRegCls;
import co.sa.mods.Register;

public class MainClsa {

	static DbHelper db = new DbHelper();
	static List<Register> li = db.retList();
	static Stream<Register> stra = li.stream();
	List<AddRegCls> lia = db.retJQuery();
	Stream<AddRegCls> strb = lia.stream();

	public static void main(String[] args) {
		
	}

	private static void methE() {
		Integer[] arr1 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		String[] arr2 = { "George Harris", "Fiona Wilson", "Ethan Clark", "Diane Miller", "Charles Brown",
				"Alice Davis", "Bob Johnson", "Jane Smith", "Mark Davis", "George Elton" };
		HashMap<Integer, String> mapa=new HashMap<Integer, String>();
		for (int i = 0; i < arr2.length; i++) {
			mapa.put(arr1[i], arr2[i]);
		}
		System.out.println("*".repeat(40));
		//1
		Object[] arra=mapa.entrySet().toArray();
		Stream.of(arra).forEach(System.out::println);
		System.out.println("*".repeat(40));
		//2
		Object[] arrb=mapa.keySet().toArray();
		Stream.of(arrb).forEach(a->{
			System.out.println(a+"\t"+mapa.get(a));
		});
		System.out.println("*".repeat(40));
		//3
		Iterator itrab=mapa.entrySet().iterator();
		itrab.forEachRemaining(System.out::println);
		System.out.println("*".repeat(40));
		//4
		List.of(mapa.entrySet()).stream().forEach(System.out::println);
		//5
		var ls=mapa.keySet();
		ls.stream().forEachOrdered(System.out::println);
		System.out.println("*".repeat(40));
		//6
		mapa.entrySet().iterator().forEachRemaining(System.out::println);
		System.out.println("*".repeat(40));
		//7
		mapa.keySet().stream().forEach(a->{
			System.out.println(a+" "+mapa.get(a));
		});
		System.out.println("*".repeat(40));
		//8
		List<Object> lsp=Arrays.asList(mapa.entrySet().toArray());
		lsp.stream().forEach(a->{
			System.out.println(a+" "+mapa.get(a));
		});
		//9
		mapa.forEach((a,b)->{
			System.out.println(a+" "+b);
		});
		//10
		mapa.entrySet().stream().collect(Collectors.toList()).forEach(System.out::println);
		//treemap
	}

	private static void methD() {
		Map<Integer, String> map = db.retList().stream().collect(Collectors.toMap(Register::getId, Register::getName));
		Iterator<Integer> itr = map.keySet().iterator();
		itr.forEachRemaining((a) -> {
			System.out.println(a + "\t" + map.get(a));
		});
		System.out.println("*".repeat(40));
		Iterator itra = map.entrySet().iterator();
		itra.forEachRemaining(n -> {
			System.out.println(n.toString());
		});
	}

	private static void methC() {
		Comparator<Register> compa = (a, b) -> b.getId() - a.getId();
		li.stream().sorted(compa).map(n -> n.getName()).forEach(System.out::println);
	}

	private static void methB() {
		List<Integer> liOne = List.of(1, 21, 32, 43, 54, 65, 76, 8, 98, 9);
		liOne.parallelStream().forEach(System.out::println);
		System.out.println("*".repeat(40));
		List<Double> liTwo = List.of(21.2222, 43.44444, 54.5556, 87.88888, 98.99999, 76.9999888);
		liTwo.parallelStream().forEach(System.out::println);
		System.out.println("*".repeat(40));
		List<Character> liThree = List.of('a', 'r', '!', '%', '&', ')', '(');
		liThree.parallelStream().forEach(System.out::println);
		System.out.println("*".repeat(40));
		List<String> liFour = List.of("Barbara", "Timsy", "Mickey", "Marjorie", "Hannah", "Montana");
		liFour.parallelStream().forEach(System.out::println);
	}

	private static void methA() {
		stra.parallel().forEach(a -> {
			System.out.println(a.toString());
		});
	}

	private static void queryEighteen() {
		Function<Register, Integer> funa = a -> a.getId();
		Function<Register, Register> funb = a -> a;
		db.retList().stream().collect(Collectors.toMap(funa, funb))
				.forEach((k, v) -> System.out.println(k + "<->" + v));
		// core i5
	}

	private static void querySeventeen() {
		Function<Register, String> funa = a -> a.getName();
		Function<Register, String> funb = a -> a.getEmail();
		db.retList().stream().collect(Collectors.toMap(funa, funb))
				.forEach((k, v) -> System.out.println(k + "<->" + v));
	}

	private static void querySixteen() {
		Map<String, String> map = db.retList().stream()
				.collect(Collectors.toMap(Register::getName, Register::getEmail));
		Iterator<String> itr = map.keySet().iterator();
		while (itr.hasNext()) {
			String j = String.valueOf(itr.next());
			System.out.println(j + "<->" + map.get(j));
		}
	}

	private static void queryThirteen() {
		List<Register> lid = db.retSpReg();
		lid.stream().forEach(System.out::println);
		System.out.println("_".repeat(30));
		db.retLista().stream().forEach(System.out::println);
		System.out.println("_".repeat(30));
		System.out.println(db.retMax());
	}

//	select avg(id) as a from register;
	private static void queryTwelve(List<Register> li) {
		var opta = li.stream().count();
		var optb = li.stream().map(n -> n.getId()).collect(Collectors.summingDouble(n -> n));
		System.out.println(optb / opta);
	}

	// select sum(id) as a from register;
	private static void queryEleven(Stream<Register> stra) {
		var pp = stra.collect(Collectors.summingInt(n -> n.getId()));
		System.out.println(pp);
	}

	// select concat(name,' ',email) as ncol from register;
	private static void tenthQuery(Stream<Register> stra) {
		Function<Register, String> fund = a -> a.getName() + " " + a.getEmail();
		List<String> lib = stra.map(fund).collect(Collectors.toList());
		ListIterator<String> liIter = lib.listIterator();
		while (liIter.hasNext()) {
			System.out.println(liIter.next());
		}
	}

//select * from register
	private static void queryNine(Stream<Register> stra) {
		stra.map(n -> n.getName()).collect(Collectors.toList()).forEach(System.out::println);
	}

	// select address from viewaddreg where name like 'g%';
	private static void eighthQuery(Stream<AddRegCls> strb) {
		Predicate<AddRegCls> preda = a -> a.getName().startsWith("g");
		Function<AddRegCls, String> funUp = (a) -> a.getAddress();
		strb.filter(preda).map(funUp).forEach(System.out::println);
	}

	// select * from viewaddreg where name like 'g%';
	private static void seventhQuery(List<AddRegCls> lia) {
		Predicate<AddRegCls> preda = a -> a.getName().startsWith("g");
		lia.stream().filter(preda).forEach(System.out::println);
	}

	// select * from viewaddreg limit 0,2;
	private static void sixthQuery(List<AddRegCls> lia) {
		lia.stream().limit(2).forEach(System.out::println);
	}

	// select * from viewaddreg;
	private static void fifthQuery(List<AddRegCls> lia) {
		lia.stream().forEach(System.out::println);
	}

	// select avg(id) as a from register;
	private static void fourthQuery(Stream<Register> stra) {
		var pp = stra.map((a) -> a.getId()).collect(Collectors.averagingInt(a -> a));
		System.out.println(pp);
	}

//	select min(id) as a from register;
	private static void thirdQuery(Stream<Register> stra) {
		var aa = stra.min((a, b) -> a.getId() - b.getId()).get().getId();
		System.out.println(aa);
	}

//	select max(id) as a from register;
	private static void secQuery(Stream<Register> stra) {
		Register r = stra.max((a, b) -> a.getId() - b.getId()).get();
		System.out.println(r.getId());
	}

	// SELECT upper(name) as a,upper(email) as b FROM deltajavamay.register;
	private static void firstQuery(Stream<Register> stra) {
		Function<Register, String> funUp = (a) -> a.getName().toUpperCase() + " " + a.getEmail().toUpperCase();
		stra.map(funUp).forEach(System.out::println);
	}
}
