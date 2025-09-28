package string_prg;
/*WAP to print number of character in string excluding space*/
public class prg2 {
	
		
		public static void main(String[] args) {
			String s="Java Is Easy";
			int count=0;
		  char[] ch=s.toCharArray();
		  for (int i = 0; i < ch.length; i++) {
			  if(ch[i] !=' ') {
					count++;
			     }
		  }
		  System.out.println("The number of character without space = : "+count);
		}
	}

