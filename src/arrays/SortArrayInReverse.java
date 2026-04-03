package arrays;

import java.util.Arrays;

public class SortArrayInReverse {

	public static void main(String[] args) {

		int arr[] = {1,5,8,6,2,4};
		
		Arrays.sort(arr);
		
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}

	}

}
