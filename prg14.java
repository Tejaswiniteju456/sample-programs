package string_prg;
/*WAP to  reverse a string using recursion*/
public class prg14 {
	public static String reversestring(String s) {
		
		if(s.length()==1) {
			return s;
		}
	 
		else {
			return s.charAt(s.length()-1)+ reversestring(s.substring(0, s.length()-1));   
			}
}
	public static void main(String[] args) {
		String s="java";
	
	   System.out.print("The reverse of given String is = "+reversestring(s));
}
	
}
