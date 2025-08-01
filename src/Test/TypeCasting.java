package Test;

public class TypeCasting {

	public static void main(String[] args) {
		
//		int i = 10;
//		double j = i;
//		
		String s = "Sita";
		String r = "ram";
		
		
//		double d = 10.1344;
//		int i =  (int) d;
		
		int hashCode = System.identityHashCode(s);
		System.out.println("Hashcode Before : "+hashCode);
		 s = s+r;
		 
		 int hashCode2 = System.identityHashCode(s);
			System.out.println("Hashcode after : "+hashCode2);
		System.out.println(s);

	}

}
