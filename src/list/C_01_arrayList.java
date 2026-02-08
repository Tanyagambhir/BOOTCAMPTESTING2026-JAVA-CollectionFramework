package list;
import java.util.ArrayList;

public class C_01_arrayList {

	public static void main(String[] args) {
		ArrayList<String> obj1= new ArrayList<String> ();
		obj1.add("selenium workkflow");
		obj1.add("QTP");
		obj1.add("Postman");
		obj1.add("Appium");
		obj1.add("Jmeter");

	String output = obj1.get(2);
	System.out.println("The output is: " + output);
	System.out.println("=================");
	
	System.out.println("The elements are: " + obj1);
	
	int ListSize = obj1.size();
	
	for (int i =0; i <ListSize; i++) {
		System.out.println("The elements in arraylist are: " + obj1.get(i));
		System.out.println("=================");	
	}
	
	for (String v : obj1) {
		System.out.println("element is : " + v);
		
	}
	
	}
}
