import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int maxvalue=Integer.MIN_VALUE;
        for (int i = 1 ; i<=n ; i++){
            int current=sc.nextInt();
          
			maxvalue=Math.max(maxvalue,current);
        }
        
    System.out.println(maxvalue);
    
        
    }

	}
Problem Statement:Largest of N numbers

Given an integer N i.e the size of the input,followed by n more integers,find the largest these N number.

sample input:
5 
10 2 3 4 12

sample Output

12
