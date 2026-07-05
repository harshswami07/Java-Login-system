import java.util.*;
public class StudentManagenmentSystem {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student>students=new ArrayList<>();
        while(true){
            //menu
            System.out.println("|n======Student Managment System======");
            System.out.println("1.add students");
            System.out.println("2.view all students");
            System.out.println("3.search student:");
            System.out.println("4.update student");
            System.out.println("5.Delete student");
            System.out.println("6.Exit");
            System.out.println("enter choice:");
            int choice=sc.nextInt();
            switch(choice){
                //students add
                case 1:
                    System.out.println("enter roll no:");
                    int roll=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter name:");
                    String name=sc.nextLine();
                    System.out.println("Enter Branch:");
                    String branch=sc.nextLine();
                    System.out.println("enter semester:");
                    int sem=sc.nextInt();
                    students.add(new Student(roll,name,branch,sem));
                    System.out.println("student added successfully!");
                    break;
                case 2:
                    for(Student s: students) {
                        s.display();
                    }
                    break;
                case 3:
                   System.out.println("Enter roll no. to search:");
                   int searchRoll= sc.nextInt();
                   boolean found= false;
                   for (Student s: students){
                       if(s.rollNo==searchRoll){
                           s.display();
                           found=true;
                           break;
                       }
                   }
                   if (!found){
                       System.out.println("student not found!");

                   }break;
                case 4:
                    System.out.println("enter roll no. to update:");
                    int updateRoll=sc.nextInt();
                    sc.nextLine();
                    boolean updated=false;
                    for (Student s : students){
                        if (s.rollNo==updateRoll){
                            System.out.println("enter new name:");
                            s.name=sc.nextLine();
                            System.out.println("enter new Branch:");
                            s.branch=sc.nextLine();
                            System.out.println("enter new semester:");
                            s.semester= sc.nextInt();
                            System.out.println("STUDENT UPDATED SUCCESSFULLY!");
                            updated=true;
                            break;
                        }
                    }
                    if (!updated){
                        System.out.println("student no found");
                    }
                    break;
                case 5:
                     System.out.println("enter roll no.");
                int deleteRoll =sc.nextInt();
                boolean deleted = false;
                for (int i=0;i<students.size();i++) {
                    if (students.get(i).rollNo == deleteRoll) {
                        students.remove(i);
                        System.out.println("sutdent remove successfully!");
                        deleted = true;
                        break;
                    }
                }
                if (!deleted){
                    System.out.println("Student not found!");
                }
                case 6:
                    System.out.println("thank you!");
                    return;
                default:
                    System.out.println("invalid choice");
                    }
            }
        }
    }
