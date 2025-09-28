package string_prg;

import java.util.Arrays;

/*WAP to find without repeating character in a string*/
public class prg16 {
	public static void main(String[] args) {
		String s = "Shradha kapoor";
		char[] s1 = s.toCharArray();

		Arrays.sort(s1);

		for (char i = 0; i < s1.length - 1; i++) {

			if (s1[i] != s1[i + 1]) {
				System.out.println("duclipate element of string are :" + s1[i + 1]);
			}
		}

	}
}
