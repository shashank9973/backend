package devplus.backend;


import java.util.*;
import java.util.stream.*;

import org.apache.logging.log4j.util.Chars;

class Employee {
    int id;
    String name;
    String department;
    int age;
    double salary;

    Employee(int id, String name, String department, int age, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + "(" + salary + ")";
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1,  "Rahul",  "IT",      25, 60000),
            new Employee(2,  "Amit",   "IT",      28, 85000),
            new Employee(3,  "Priya",  "HR",      26, 50000),
            new Employee(4,  "Neha",   "HR",      30, 85000),
            new Employee(5,  "Vikas",  "Finance", 32, 90000),
            new Employee(6,  "Sneha",  "Finance", 27, 65000),
            new Employee(7,  "Karan",  "IT",      29, 95000),
            new Employee(8,  "Anjali", "HR",      24, 60000),
            new Employee(9,  "Rohit",  "Finance", 35, 80000),
            new Employee(10, "Pooja",  "IT",      31, 70000)
        );
		

        //List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		// String str = "swiss";
        // Character ch = str.chars().mapToObj(c -> (char) c).filter(c -> str.indexOf(c) != str.lastIndexOf(c)).findFirst().orElse(null);
		// System.out.print(ch);


		// String[] str = {"eat","tea","tan","ate","nat","bat"};
		// List<String> list = Arrays.stream(str).toList();
		// Map<Object,List<String>> hm = list.stream().collect(Collectors.groupingBy(word -> {
		// 	char[] chars =  word.toCharArray();
		// 	Arrays.sort(chars);
		// 	return new String(chars);
		// }));
		// System.out.print(hm.values());
		
		// Optional<Employee> hm1 = employees.stream().max(Comparator.comparingDouble(e -> e.salary));
		// Optional<Employee> hm2 = employees.stream().min(Comparator.comparingDouble(e -> e.salary));
		
		// String str = "madam";
		// Boolean bool = IntStream.range(0, str.length()/2).allMatch(i -> str.charAt(i) == str.charAt(str.length() - i -1));
		// System.out.print(bool);
        

		String str = "This is java and ramayana";
		
		String res = Arrays.stream(str.split(" ")).max(Comparator.comparing(String :: length)).get();
        // Map<String,Optional<Employee>> list = employees.stream().collect(Collectors.groupingBy(e -> e.department,Collectors.maxBy(Comparator.comparingDouble(e -> e.salary))));
		// System.out.print(list);
		//System.out.println(ma);
        
		// String str = "madam";
		// boolean value = IntStream.range(0,str.length()/2).allMatch(i -> str.charAt(i) == str.charAt(str.length()-i-1));
        

        // String[] str = {"eat","tea","tan","ate","nat","bat"};
		// Collection<List<String>> value = Arrays.stream(str).
		// 								 collect(Collectors.groupingBy
		// 								 (word -> Arrays.stream(word.split("")).sorted().collect(Collectors.joining()))).values();
		
		// System.out.print(value);


		// String str = "I love java language";
		// //List<String> list = Arrays.asList(str.split(""));

		// String longest = Arrays.stream(str.split(" "))
		// 				 .max(Comparator.comparingInt(String :: length)).get();
		
		// System.out.print(longest);

		// List<Integer> list = List.of(1,2,3,4,5,6,7,8,9,10);
		// List<Integer> even = list.stream().filter(x -> x%2 == 0).toList();
		// List<Integer> square = list.stream().filter(x -> x%2 != 0).map(x -> x*x).toList();
		// System.out.print(even);
		// System.out.print(square);
  

		// List<Integer> list = Arrays.asList(10,45,32,45,8,27);

		// int max = list.stream().mapToInt(Integer :: intValue).max().getAsInt();

		// double sum = list.stream().mapToInt(Integer :: intValue).sum();

		// System.out.println(max);
		// System.out.println(sum);

		







        // Write your S1 to S4 solutions here
		
		// String[] str = {"a","bb","cc","ddd","e"};
		// List<String> list = Arrays.stream(str).toList();

		// Map<String,Integer> hmr = list.stream().collect(Collectors.toMap(x -> x, String :: length));
		// System.out.print(hmr);
		 //List<String> words = Arrays.asList("Java", "Spring", "SQL", "Java", "Python", "Spring", "Java");

		// Map<String,Long> hm = words.stream().collect(Collectors.toMap(e->e , Collectors.counting()));
		// System.out.print(hm);

		// Map<String,Integer> hm = words.stream().collect(Collectors.toMap(e->e , e -> 1 , Integer :: sum , LinkedHashMap :: new));

		// System.out.print(hm);



    }
}