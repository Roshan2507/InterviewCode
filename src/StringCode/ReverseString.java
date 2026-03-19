package StringCode;

public class ReverseString {

	public static void main(String[] args) {

		String str = "Roshan";
		
		//Using inbuilt methods
		
		StringBuilder sb = new StringBuilder(str).reverse();
     	System.out.println(sb);
     	
     	StringBuffer sbr = new StringBuffer(str);
     	
     	String rev =sbr.reverse().toString();
     	System.out.println(rev);
     	
//     	
//     	//using charAt method
//     	
//     	for(int i=str.length()-1;i>=0;i--)
//     	{
//     		System.out.print(str.charAt(i));
//     	}
//     	
//     	//using char array
//     	System.out.println("");
//     	char []ch = str.toCharArray();
//     	for(int i=ch.length-1;i>=0;i--)
//     	{
//     		System.out.print(ch[i]);
//     	}
	}

}
