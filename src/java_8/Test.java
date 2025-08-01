package java_8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;

import java.util.Set;

 public class Test{
	 
	 public static void main(String [] args) {
		 
		ArrayList<String> names = new ArrayList<String>();
		names.add("Tata");
		names.add("Suzuki");
		names.add("Bmw");
		
		names.add("Tata");
		names.add("Audi");
		
//		LinkedHashSet <String> cars = new LinkedHashSet<>(names);
//		
		Test value = new Test();
		List<String> n =value.elements(names);
		
		System.out.println(n);
//		
	 }
	 
	 public List<String> elements(List names){
		 LinkedHashSet <String> cars = new LinkedHashSet<>(names);
		 ArrayList<String> al= new ArrayList<>(cars);
		 
		 return (al);
		 
	 }
 }

