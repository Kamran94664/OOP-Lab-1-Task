package Task;
import java.util.Scanner;
public class Task3 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter The Number for Table: ");
        int n=s.nextInt();
        s.nextLine();
        System.out.println("========Table========");
        for(int i=0;i<10;i++){

            System.out.printf("(%d) %d x %d= %d\n",i+1,n,i+1,(n*(i+1)));

        }
        s.close();
    }
}
