package stringName;

public class BufferBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuffer sb = new StringBuffer("hello");
		System.out.println(sb);
		StringBuilder sbs = new StringBuilder("hi");
		System.out.println(sbs);

		
		//insert method - used to insert object based on index
		sb.insert(5, "s");
		System.out.println(sb);
		
		//append - used to add new string at the end of another string
		sb.append(" parvathy");
		System.out.println(sb);
		
		//replace - used to replace set of characters with other set of characters based on starting and ending index
		sb.replace(1, 4, "iii");
		System.out.println(sb);
		
		//reverse - used to reverse string
		sb.reverse();
		System.out.println(sb);
		
		//delete - used to delete string based on index
		sb.delete(7, 8);
		System.out.println(sb);
		
		
	}

}
