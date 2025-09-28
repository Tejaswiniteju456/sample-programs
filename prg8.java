package string_prg;

/*   WAP to reverse a sentence*/
public class prg8 {
	public static void main(String[] args) {

		String s = "java is a programming language";
		String[] x = s.split(" ");

		String s1 = "";
		for (int i = x.length-1; i >= 0; i--) {

			s1 = s1 + x[i] + " ";

		}
		System.out.println(s);
		System.out.println(s1);
	}
}
