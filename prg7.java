package string_prg;
public class prg7 {
	public static void bubblesort(char[] a) {
		for(int i=0;i<a.length;i++) {
			for(int j=1;j<a.length-i;j++) {
				if(a[j-1]>a[j])
				{
					char temp=a[j-1];
					a[j-1]=a[j];
					a[j]=temp;
					
				}
			}
		}
	}

		public static void main(String[] args) {
		String s="tejaswini";
		char[] ch = s.toCharArray();
		bubblesort(ch);
		String s1=new String(ch);
		 System.out.println(s1);
}
}
