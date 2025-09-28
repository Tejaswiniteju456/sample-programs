package string_prg;
/*WAP to count number of vowels,consonants,digits*/
public class prg13 {

	public static void main(String[] args) {
		 String s= "Radhika  is 45 years old and still beautifull";
		 s.toLowerCase();
		 char[] ch=s.toCharArray();
		 int v=0;
		 int c=0;
	     int n=0;
	     for (char i :ch) {
	    	 if(i=='a'||i=='e'||i=='i'||i=='o'||i=='u') {
	    		 v++;
	    	 }
	    	 else if (i>='a'&&i<='z') {
	    		 c++;
	    	 }
	    	 else if(i>='1'&&i<='9') {
	    		 n++;
	    	 }
	    		 
	    	 }
	     System.out.println("no of vowels are :"+v);
	     System.out.println("no of consonants are :"+c);
	     System.out.println("no of digits are :"+n);
		}
		 
		
}
