package string_prg;
/* WAP to find longest word in sentence*/
public class prg10 {
	public static void main(String[] args) {
		

String s="java is a programming language";
String[] x = s.split(" ");
String longest="";
for (int i = 0; i < x.length; i++) {
	if(x[i].length()>longest.length()) {
		longest=x[i];
	}
}
System.out.println(longest);
}
}
