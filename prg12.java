package string_prg;
/*WAP to count length of string without using in built function*/
public class prg12 {
	
	
	public static void main(String[] args) {
		 String s= "Deepika";
		 
		 char[] ch=s.toCharArray();
		 int length=0;
		 for(char lv:ch) {
			 length++;
			 
		 }
		 System.out.println(length);
	}

}
