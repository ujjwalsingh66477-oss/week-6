package week6;

import java.util.*;
public class qn1 {
	public static void main(String[] args) {
		ArrayList <String> students = new ArrayList<>();
		
		students.add("Ujjwal");
		students.add("Sujal");
		students.add("Avishek");
		students.add("Sudhamshu");
		students.add("Saugat");
		
		students.remove(2);
		
		System.out.println(students);
	}
}
