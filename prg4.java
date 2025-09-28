package string_prg;

public class prg4 {
public static void main(String[] args) {
	String s="Java";
	String s1="";
	for(int i=s.length()-1;i>=0;i--) { 
		
       s1=s1+s.charAt(i);
	    
	   }
	System.out.println("The reverse of given String is = "+s1);
}
}


