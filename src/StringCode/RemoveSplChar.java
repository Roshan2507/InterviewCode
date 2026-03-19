package StringCode;

public class RemoveSplChar {

	public static void main(String[] args) {

		String str ="j%av@&a#st!*ar";
		
		String planestr =str.replaceAll("[^0-9A-Za-z]", "");
		System.out.println(planestr);
		
		//remove white space
		
		String str2="ja va s tar";
		String removeSpace =str2.replaceAll(" ", "");
		System.out.println(removeSpace);
	}

}
