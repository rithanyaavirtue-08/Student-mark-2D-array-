import java.util.Scanner;

public class Main{
    public static void main(String []args){

        Students student1=new Students();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name of Student1:");
        String s1=sc.nextLine();
        student1.setStudentName(s1);
        System.out.println("Enter the Subject1:");
        String sub1=sc.nextLine();
        student1.setStudentName(sub1);

        System.out.println("Enter the Subject2:");
        String sub2=sc.nextLine();
        student1.setStudentName(sub2);

        Subject subject=new Subject();
        subject.setMark1(80);
        subject.setMark2(89);

        Students student2=new Students();
        System.out.println("Enter the name of Student2:");
        String s2=sc.nextLine();
        student2.setStudentName(s2);
        System.out.println("Enter the Subject1:");
        String su1=sc.nextLine();
        student2.setStudentName(su1);

        System.out.println("Enter the Subject2:");
        String su2=sc.nextLine();
        student2.setStudentName(su2);

        Subject subject2=new Subject();
        subject2.setMark1(87);
        subject2.setMark2(99);



        int [][] arr=new int[2][2];

        arr[0][0]=subject.getMark1();
        arr[0][1]=subject.getMark2();

        arr[1][0]=subject2.getMark1();
        arr[1][1]=subject2.getMark2();


        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("toString:");
        System.out.println(subject);


    }






    }
