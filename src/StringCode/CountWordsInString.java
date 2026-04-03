package StringCode;

public class CountWordsInString 
{
	
		 public static void main(String[] args) 
		 {
		 String str = "Automation testing with Java";
		 String[] words = str.trim().split("\\s+");
		 System.out.println("Words: " + words.length);
		 
		 
		 for(String str1:words)
		 {
			 System.out.println(str1+" : "+str1.length());
		 }
		
		 }
}
