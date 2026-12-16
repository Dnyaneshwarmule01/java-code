import java.io.*;
import java.lang.*;
import java.util.*;

class evenodd{
	public static void main(String args[]){
		int a []= new int[5];
		int evensum=0;
		int oddsum=0;
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter the array");
		for(int i=0;i<a.length;i++){
			a[i]=s1.nextInt();
			
		}
		System.out.println("Even number ");
		for(int i=0;i<a.length;i++)
		{
			if (a[i]%2==0){
			System.out.println(a[i]+" ");
			evensum=evensum+a[i];
			}
		}
		System.out.println("even number sum:"+evensum);
		
		System.out.println("odd number ");
		for(int i=0;i<a.length;i++)
		{
			if (a[i]%2 !=0){
			System.out.println(a[i]+" ");
			oddsum=oddsum+a[i];
			}
			
			
		
		}
		System.out.println("odd number sum:"+oddsum);
		
	}
}