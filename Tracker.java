package project1;
import java.util.Scanner;

public class Tracker {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        String marks="0";
        int valid=0;
        int total=0;
        double average=0;
        int max=0;
        int min=0;
        String name="0";
        String Id="0";
        int[] grades=new int[0];
        int choice=0;

        do {
            System.out.print("Menu:\n"
                    +"1.Enter Student Details\n"
                    +"2.Enter Marks\n"
                    +"3.Display Marks Info\n"
                    +"4.Display Student Details\n"
                    +"5.Exit\n"
                    +"Enter your choice:");
            choice=input.nextInt();
            input.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("Enter Student Name:");
                    name=input.nextLine().trim();
                    if(!name.isEmpty()){
                        name=name.substring(0,1).toUpperCase()+name.substring(1).toLowerCase();
                    }

                    System.out.println("Enter Student Id:");
                    Id=input.nextLine().trim();
                    if(!Id.matches("4\\d{8}")){
                        System.out.println("Invalid id,must start with 4 and be 9 numbers");
                        Id = "";
                    }

                    System.out.println("How many courses last semester:");
                    int courses=input.nextInt();
                    if (courses > 5 || courses <= 0) {
                        System.out.println("Courses should not be more than 5 and less than 0");
                    } else {
                        System.out.println("Details saved!");
                    }
                    break;

                case 2:
                    System.out.println("Enter the Marks for 5 subjects separated by space");
                marks=input.nextLine().trim();
                String[] mark=marks.split(" ");
                grades=new int[mark.length];
                valid=0;
                for(int i=0;i<mark.length;i++){
                    int grade=Integer.parseInt(mark[i]);
                    if(grade>=0 && grade<=100){
                        grades[valid++]=grade;
                    } 
                    else {
                        System.out.println("Invalid grade,Must be between 0 and 100");
                    }
                }
                break;


                case 3:
                    total=0;
                    max=Integer.MIN_VALUE;
                    min=Integer.MAX_VALUE;

                    for(int i=0;i<valid;i++){
                        int grade=grades[i];
                        total+=grade;
                        if(grade>max)max=grade;
                        if(grade<min)min=grade;
                    }

                    if(valid>0){
                        average=total/(double)valid;
                    }

                    System.out.println("\nGrade\tF/P");
                    System.out.println("----------------");
                    for(int i=0;i<valid;i++){
                        int grade=grades[i];
                        String status=(grade>=60)?"Pass":"Fail";
                        System.out.println(grade+"\t"+status);
                    }
                    System.out.println("\nTotal = "+total);
                    System.out.println("Average = "+average);
                    System.out.println("Maximum = "+max);
                    System.out.println("minimum = "+min);
                    break;

                case 4:
                    System.out.println("\nStudent Name: "+name);
                    System.out.println("Student ID: "+Id);

                    System.out.println("\nGrade\tF/P");
                    System.out.println("----------------");
                    for(int i=0;i<valid;i++){
                        int grade=grades[i];
                        String status=(grade>=60)?"Pass":"Fail";
                        System.out.println(grade+"\t"+status);
                    }
                    System.out.println("\nTotal = "+total);
                    System.out.println("Average = "+average);
                    System.out.println("Maximum = "+max);
                    System.out.println("minimum = "+min);
                    break;

                case 5:
                    System.out.println("You have closed the menu!");
                    break;

                default:
                    System.out.println("invalid choice, try again!");
            }
        } while(choice!=5);

    }
}






	


