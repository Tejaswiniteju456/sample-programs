package string_prg;
/*WAP write a to check whether a string is palindrome*/
public class prg5 {
	public static void main(String[] args) {
		String s="java";
		String s1="";
		for(int i=s.length()-1;i>=0;i--) { 
			
	       s1=s1+s.charAt(i);
		    
		   }
		System.out.println("The reverse of given String is = "+s1);
		if(s.equals(s1)) {
			System.out.println(s+" is palindrome");
		}
		else {
			System.out.println(s+" is not palindrome");
		}
	}
}
