package scanItCompany;

public class StringSplit_Rev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str ="my name is roshan. hello";
		
		String res = str.substring(str.indexOf("s")+2,str.indexOf("."));
		System.out.println(res);
		
		StringBuffer sb = new StringBuffer(res);
        String rev=	sb.reverse().toString();
	       System.out.println(rev);
	       
	       
	       
	       // aaproch 2nd
	       String result ="";
	       
	   String [] str2=str.split(" ");    
	   
	   for(String s :str2)
	   {
		   if(s.contains("roshan"))
		   {
		   System.out.println(s.replace(".", ""));
		    result =s.replace(".", "");
		   }
	   }
	   
	   StringBuffer sb2 = new StringBuffer(result);
	   String reverse = sb2.reverse().toString();
	   System.out.println(reverse);

	}

}
