package string_prg;

public class prg3 {

	public static void main(String[] args) {
		String s = "Java";
		String s1 = "";
		char[] ch = s.toCharArray();
		for (int i = ch.length - 1; i >= 0; i--) {

			s1 = s1 + ch[i];
		}
		System.out.println("The reverse of given String is = " + s1);
	}
}