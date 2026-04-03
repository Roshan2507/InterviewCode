package StringCode;

import java.util.HashSet;
import java.util.Set;

public class DuplicateCharInString {

	public static void main(String[] args) {

		String str ="programming";
		char[] res= str.toCharArray();
		//char [] res1= new char[str.length()];
		System.out.println(str);
		System.out.print("Duplicate character is :");
		for(int i=0;i<str.length();i++)
		{
			for(int j=i+1;j<str.length();j++)
			{
				if(res[i]==res[j])
				{
					//res1[i]+=res[j];
					System.out.print(res[i]);
					//break;
				}
			}
		}
		System.out.println();
		
		//using set
		
		Set<Character> seen = new HashSet<>();
		Set<Character> duplicate = new HashSet<>();
		
		for(char c :str.toCharArray())
		{
			if(!seen.add(c)) {
				duplicate.add(c);
			}
		}
		System.out.println("Duplicate character is : "+duplicate);
	}

}