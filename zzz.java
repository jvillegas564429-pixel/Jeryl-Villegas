package test;
import java.util.Scanner;

public class zzz {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Current Array:");
		int numbers[][]= {{100,200,300,400},{10,20,30,40},{1,2,3,4},{5,15,30,90}};
		
		for(int i = 0; i < numbers.length; i++) {
            for(int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + "\t");
                
            }
            System.out.println();
        }
		
		for(int i = 0; i < numbers.length; i++) {
			for(int j = 0; j < numbers[i].length; j++) {
				if(numbers[i][j]==15) {
					System.out.println("\nNumber 15 is found at indices " + i + " & " + j);
                    int x = i;
                    int y = j;
                    System.out.println("x = " + x + ", y = " + y);
                    numbers[i][j] = 99;
                    
				}
			}
		}
		System.out.println("\nUpdated 2DArray:");
    		        for(int i = 0; i < numbers.length; i++) {
    		            for(int j = 0; j < numbers[i].length; j++) {
    		                System.out.print(numbers[i][j] + "\t");
    		            }
    		            System.out.println();
                    
				}
			}
		}

