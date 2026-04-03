package StringCode;

public class ReverseWordInString {

	public static void main(String[] args) {

		String str = "Welcome to Java";
		
		String arr[] = str.split(" ");
		StringBuffer sb;	
		for(String rev: arr)
		{
			//System.out.print(rev);
			for(int i=rev.length()-1;i>=0;i--)
			{
				System.out.print(rev.charAt(i));
			}
			System.out.print(" ");
			sb  = new StringBuffer(rev);
		
			String res=sb.reverse().toString();
			//System.out.print(res+" ");
			
		}
	}

}
