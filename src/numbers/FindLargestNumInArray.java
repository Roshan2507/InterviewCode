package numbers;

public class FindLargestNumInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {12,34,56,78,90};
		int max = arr[0];
		
		for(int num:arr)
		{
			if(num>max)
			{
				max=num;
			
			}
			
		}
		System.out.println(max);

	}

}
