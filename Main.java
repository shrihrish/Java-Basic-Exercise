import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		
		List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(1, "abc", 28, 123, "F", "HR", "Blore", 2020));
		empList.add(new Employee(2, "xyz", 29, 120, "F", "HR", "Hyderabad", 2015));
		empList.add(new Employee(3, "efg", 30, 115, "M", "HR", "Chennai", 2014));
		empList.add(new Employee(4, "def", 32, 125, "F", "HR", "Chennai", 2013));
		empList.add(new Employee(5, "ijk", 22, 150, "F", "IT", "Noida", 2013));
		empList.add(new Employee(6, "mno", 27, 400000, "M", "IT", "Gurugram", 2017));
		empList.add(new Employee(7, "uvw", 26, 130, "F", "IT", "Pune", 2016));
		empList.add(new Employee(8, "pqr", 23, 145, "M", "IT", "Trivandam", 2015));
		empList.add(new Employee(9, "stv", 25, 160, "M", "IT", "Blore", 2010));
		
		
		//find the emp whose salary is < 50000 , add 10000 to their salary and provide updated list
		//	List<Employee> filteredlist = empList.stream()
		//			.map(emp -> { 
		//				if (emp.getSalary() < 50000) {
		//			emp.setSalary(emp.getSalary() + 10000);
		//				}
		//				return emp;
		//	})
		//			.collect(Collectors.toList());

		// System.out.println("employee salary greater than 50000 : " + filteredlist);
	
//	------------------
	
		//grouping By dept name 
//		Map<String,List<Employee>> map = empList.stream().collect(Collectors.groupingBy(Employee::getDeptName));
//		System.out.println("\n " + map );
		//System.out.print(empList.stream().filter(s -> s.getCity().startsWith("C")).collect(Collectors.toList()));


		
		
		
		/*
		 * Map<String,List<Employee>> map =
		 * empList.stream().collect(Collectors.groupingBy(Employee::getCity));
		 * System.out.println(map);
		 */
		 
		
		  //count of male & female present in organization 
			/*
			 * Map<String,Long> countofmaleAndfemale =
			 * empList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors
			 * .counting())); System.out.println(countofmaleAndfemale);
			 */
		 
		
		
		  //print the names of all departments
		  //empList.stream().map(Employee::getDeptName).distinct().forEach(System.out::println);
		 	 
		
		
		  //employee whose age is > 28 
		//empList.stream().filter(e ->e.getAge() >  28).collect(Collectors.toList()).forEach(System.out::println);
		//empList.stream().filter(e ->e.getName().startsWith("e")).collect(Collectors.toList()).forEach(System.out::println);

	
		
		  //employee max age 
			/*
			 * OptionalInt max = empList.stream().mapToInt(Employee::getAge).max();
			 * if(max.isPresent()) System.out.println("Max age of employee :" + max);
			 */
	
		//Avg age of male & female employees 
		/* Map<String,Double> map =
	  empList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors
	  .averagingInt(Employee::getAge))); System.out.println(map);
		 */
		
		
		/*
		 * Number of employee in each department Map<String,Long> map =
		 * empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
		 * Collectors.counting())); System.out.println(map);
		 */
		
		
	
		
		  Optional<Employee> youngemp = empList.stream().filter(emp ->emp.getGender()
		  == "F").min(Comparator.comparingInt(Employee::getAge));
		  System.out.println(youngemp.get());
		 
		
	
		/*
		 * Map<Boolean, List<Employee>> partionedlist =
		 * empList.stream().collect(Collectors.partitioningBy(e -> e.getAge() > 30));
		 * 
		 * Set<Map.Entry<Boolean, List<Employee>>> empSet = partionedlist.entrySet();
		 * 
		 * for(Map.Entry<Boolean, List<Employee>> entry : empSet) {
		 * if(Boolean.TRUE.equals(entry.getKey())) {
		 * System.out.println("Employee's age is greater than 30" + entry.getValue()); }
		 * else { System.out.println("Employee  age is less than 30" +
		 * entry.getValue()); }
		 * 
		 * }
		 */
	 
		
	
	  //find the department where highest no of employee 
		/*
		 * Map.Entry<String, Long> noOfEmployeeInDept =
		 * empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
		 * Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue())
		 * .get();
		 * 
		 * System.out.println(noOfEmployeeInDept);
		 */
	 
		
	
		/*
		 * //find if there any employee in HR dept
		 * 
		 * Optional<Employee> emp = empList.stream().filter(e ->
		 * e.getDeptName().equalsIgnoreCase("HR")).findAny();
		 * 
		 * System.out.println(emp);
		 */
	 
	
	    //Find the department names that these employees work for, where the number
	    //of employees in the department is over 3.
	  
		/*
		 * empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
		 * Collectors.counting())). entrySet().stream().filter(entry -> entry.getValue()
		 * > 3).forEach(System.out::println);
		 */
	 
		
		
		/*
		 * // Find all employees who lives in ‘Blore’ city, sort them by their name and
		 * //print the names of employees. empList.stream().filter(e ->
		 * e.getCity().contentEquals("Blore")).sorted(Comparator.comparing(Employee::
		 * getName)).forEach(System.out::println);
		 */

		/*
		 * // No of employees in the organisation.
		 * System.out.println(empList.stream().collect(Collectors.counting()));
		 * empList.stream().collect(Collectors.counting());
		 */

		/*
		 * //18. Find employee count in every department Map<String,Long>
		 * empListinEveryDept =
		 * empList.stream().collect(Collectors.groupingBy(Employee::getDeptName,
		 * Collectors.counting()));
		 * 
		 * System.out.println(empListinEveryDept);
		 */
		
		/*
		 * //19. Find the department which has the highest number of employees.
		 * Map<String, Long> employeeCountInDepartmentMap =
		 * empList.stream().collect(Collectors. groupingBy(Employee::getDeptName,
		 * Collectors.counting()));
		 * 
		 * Optional<Map.Entry<String, Long>> deptwithHighestNoOfEmployee =
		 * employeeCountInDepartmentMap.entrySet().stream().max(Map.Entry.
		 * comparingByValue());
		 * 
		 * System.out.println("Dept with highest no of employee : " +
		 * deptwithHighestNoOfEmployee.get());
		 */
	
		
		/*
		 * System.out.println("Sorting by name and age"); Comparator<Employee>
		 * comparator1 = Comparator.comparing(Employee::getName); Comparator<Employee>
		 * comparator2 = Comparator.comparing(Employee::getAge);
		 * 
		 * empList.stream().sorted(comparator1.thenComparing(comparator2)).forEach(
		 * System.out::println);
		 */
		 
	}

	
}
