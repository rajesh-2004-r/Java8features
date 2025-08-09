package lamdaexp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

class Employe{
	int eid;
	String name;
	String dept;
	double sal;
	public Employe(int eid, String name, String dept,double sal) {
		super();
		this.eid = eid;
		this.name = name;
		this.dept = dept;
		this.sal=sal;
	}
	
	
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", dept=" + dept + ",sal=" +sal +"]";
	}


	public int getEid() {
		return eid;
	}


	public void setEid(int eid) {
		this.eid = eid;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDept() {
		return dept;
	}


	public void setDept(String dept) {
		this.dept = dept;
	}


	public double getSal() {
		return sal;
	}


	public void setSal(double sal) {
		this.sal = sal;
	}
	
	
}
public class StreamAPI {


	public static void main(String[] args) {
//		List<Integer> list=Arrays.asList(1,2,3,4,5,6);
//		System.out.println("Square odf Each number");
//		list.stream()
//		.map(n->n*n)
//		.forEach(System.out::println);
//		
//		Stream<Integer> stream=list.stream();
//		stream
//		.filter(i->(i%2==0))
//		.forEach(System.out::println);
//		
//	
//List<Integer> oddNumber=list.stream()
//.filter(i->(i%2!=0))
//.toList();
//oddNumber.forEach(System.out::println);
//
//
//
//List<String> elist=Arrays.asList("Raju","Raja","Rajesh","Nithish","Vinay","Sudeep");
//elist
//.stream()
//.filter(name->name.startsWith("N"))
//.forEach(System.out::println);
		
		
List<Employe> elist=Arrays.asList(new Employe(1,"Nithish","Dev",60000),
		new Employe(2,"Rajesh","Java",170000),new Employe(3,"Sagar","Python",50000));

Employe emp=elist.stream()
.max(Comparator.comparing(Employe::getSal))
.orElseThrow();
System.out.println("*******Highest salary******");
System.out.println(emp);
System.out.println();

//elist
//.stream()
//.filter(e->e.dept.equals("Java"))
//.forEach(System.out::println);
//
//eList.stream()
//.map(n->n.toUpperCase())
//.forEach(System.out::println);
//System.out.println();


System.out.println("****************After Sorting***************");

elist.stream()
.sorted(Comparator.comparing(Employe::getName).reversed())
.forEach(System.out::println);
System.out.println();

System.out.println("************** FlatMap***************");
List<String > developers=
Arrays.asList("Sandesh","Naveen", "Ravi", "Nehru","Vishwas", "Rahul", "Pavan", "Sharath" , "Rakshith", "Shashank");
List<String> testers=Arrays. asList( "Rajesh", "Nitish", "Tirumala", "Shalini","Saad", "Neha", "Saad", "Vinay","Vaishnav");

List<List<String>> Employee=Arrays.asList(developers,testers);
System.out.println(Employee);
List<String> emplist=Employee
.stream()
.flatMap(List::stream)
.toList();
System.out.println(emplist);
System.out.println();

System.out.println("************Removing Duplicates*****************");
testers.stream()
.distinct()
.forEach(System.out::println);
System.out.println();

System.out.println("*********Second Highest Salary*********");

elist.stream()
.sorted(Comparator
		 .comparing(Employe::getSal).reversed())
.skip(1)
.limit(1)
.forEach(System.out::println);
	}
	

}
