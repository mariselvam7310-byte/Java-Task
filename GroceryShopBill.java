import java.util.Scanner;
import java.util.Arrays;
public class GroceryShopBill{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);

System.out.println("Enter the number of products:");
int Size=sc.nextInt();

int[] arr=new int[Size];

for(int i=0;i<Size;i++)
{
System.out.println("Enter the product "+(i+1) +" price");
arr[i]=sc.nextInt();
}

int Total=0;

for(int i=0;i<Size;i++)
{
Total+=arr[i];
}

System.out.println("Total Amount = "+Total);
}
}