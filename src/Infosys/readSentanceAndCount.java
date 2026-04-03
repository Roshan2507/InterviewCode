package Infosys;

public class readSentanceAndCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "my name, is. roshan!";
		
		String [] str2= str.split(" ");
		
		for(String res: str2)
		{
			System.out.println(res.replaceAll("[^a-zA-z0-9]","")+" :"+res.length());
		}

	}

}
