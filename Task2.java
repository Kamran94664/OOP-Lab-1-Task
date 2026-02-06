package Task;
import java.util.Scanner;
public class Task2 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
            char choice;
            System.out.print("How Many Number Between 1 to 100: ");
            int n= sc.nextInt();
            sc.nextLine();
            int sumOdd=0;         //Sum for Odd
            int sumEven=0;        //Sum for even
            for(int i=0;i<n;i++){
                System.out.print("Enter The Number: ");
                int k= sc.nextInt();
                sc.nextLine();

                    if(k%2==0){
                            sumEven+=k;
                    }
                    else{
                        sumOdd+=k;
                         }
            }
            System.out.println("The Sum of Odd Numbers Are: "+ (int) sumOdd);
            System.out.println("The Sum of Even Numbers Are: "+(int)sumEven);

            sc.close();
    }
}
