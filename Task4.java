package Task;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);

        System.out.print("What are the Number of Students: ");
        int a=s.nextInt();
        s.nextLine();
        float avg=0;
        float sum=0;
        int pass=0;
        int fail=0;
        float marks=0;
        for(int i=0;i<a;i++){
            System.out.print("Enter the Number of Marks: ");
            marks=s.nextFloat();
            sum+=marks;
            if(marks>=60){
                pass++;
            }
            else if(marks<60){
                fail++;
            }
        }
        avg=sum/a;
        System.out.printf("The Number of Students: %d\n",a);
        System.out.println("The Average: "+(float)avg);
        System.out.println("The Total Number of Student that Passed: "+(int)pass);
        System.out.println("The Total Number of Student that Failed: "+(int)fail);

        s.close();
    }
}
