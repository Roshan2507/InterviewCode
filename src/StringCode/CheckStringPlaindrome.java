package StringCode;

public class CheckStringPlaindrome {

	public static void main(String[] args) {

		String str ="madamr";
		
		StringBuilder sb = new StringBuilder(str);
		String rev=sb.reverse().toString();
		
		if(str.equals(rev))
		{
			System.out.println("String is palindrome");
		}
		else
		{
			System.out.println("String is not palindrome");
		}
	}

}
