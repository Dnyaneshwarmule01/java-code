import java.io.*;
import java.lang.*;
import java.util.*;

class array {
	public static void main(String args[]){
		int a []= new int[3];
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter array");
		for (int i=0;i<3;i++){
			a[i]=s1.nextInt();
			
		}
		
		for (int i=0;i<3;i++){
			System.out.print(a[i] + " ");
		}
		
	}
}