import java.io.*;
import java.lang.*;
import java.util.*;

class sumOfarray{
	public static void main(String args[]){
		int arr[]=new int[5];
		int sum=0;
		Scanner s1= new Scanner(System.in);
			System.out.println("Enter Element");
		
		for (int i= 0; i<arr.length;i++){
			arr[i]=s1.nextInt();
		}
		
		for (int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
			sum=sum+arr[i];
		}
	System.out.println("Sum of the element:"+sum);
	}
}