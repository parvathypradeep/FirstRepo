package stringName;

public class StringProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Parvathy"; //literal
		System.out.println(s);

		String n = new String("Hello"); //new keyword
		System.out.println(n);
		
		//charAt - is a method used to return characters in string based on index
		char c1 = s.charAt(3);
		System.out.println(c1);
		
		//length - is a method used to return the size or length of the string
		System.out.println(s.length());
		
		//concat - is a method used to add 2 strings
		System.out.println(s.concat(n));
		System.out.println(s);
		
		//contains - to check whether a word or character in string. If the value is present , return true value, else return false value.
		System.out.println(s.contains(n));  //false condition
		System.out.println(s.contains("arv"));  //true condition
		
		//toUpperCase - used to convert small letters to capital letters
		System.out.println(s.toUpperCase());
		
		//toLowerCase - used to convert capital letters to small letters
		System.out.println(s.toLowerCase());
		
		//isEmpty - used to check whether a string is empty or not. If the value is present , return true value, else return false value.
		System.out.println(s.isEmpty());  //false condition
		String s2 = "";
		System.out.println(s2.isEmpty());  //true condition
		
		//value() - to convert any data type to string.
		int s3 = 12;
		System.out.println(String.valueOf(s3));
		
		//equals - check whether 2 strings are equal or not . It is case sensitive.
		String s4 = "java";
		String s5 = "Java";
		String s6 = "java";
		String s7 = "selenium";
		System.out.println(s4.equals(s5)); // false condition , since it is case sensitive
		System.out.println(s4.equals(s6));
		System.out.println(s4.equals(s7));
		
		//equal ignore case - ignore differences in case ,i.e, case insensitive
		System.out.println(s4.equalsIgnoreCase(s5));
		
		//== operator
		System.out.println(s4==s6);
		String s8 = new String("java"); // returns true since value is same
		System.out.println(s4==s8);  // returns false since both have diff memory loaction ,i.e, compare reference
		
		
	}
	


}
