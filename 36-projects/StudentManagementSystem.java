import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    private static class Student {
        int id; String name; double marks;
        Student(int id, String name, double marks) { this.id=id; this.name=name; this.marks=marks; }
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in); ArrayList<Student> students=new ArrayList<>(); int nextId=1;
        while(true){
            System.out.println("\n1 Add  2 List  3 Search  4 Delete  0 Exit");
            System.out.print("Choice: "); if(!in.hasNextInt())break; int choice=in.nextInt(); in.nextLine();
            if(choice==0)break;
            if(choice==1){System.out.print("Name: ");String name=in.nextLine().trim();System.out.print("Marks (0-100): ");if(!in.hasNextDouble()){System.out.println("Invalid marks.");break;}double marks=in.nextDouble();in.nextLine();if(name.isEmpty()||marks<0||marks>100){System.out.println("Name and marks are invalid.");continue;}students.add(new Student(nextId++,name,marks));System.out.println("Student added.");}
            else if(choice==2){if(students.isEmpty())System.out.println("No students.");else for(Student s:students)System.out.printf("%d: %s (%.2f)%%\n",s.id,s.name,s.marks);}
            else if(choice==3||choice==4){System.out.print("Student ID: ");if(!in.hasNextInt()){System.out.println("Invalid ID.");break;}int id=in.nextInt();in.nextLine();int found=-1;for(int i=0;i<students.size();i++)if(students.get(i).id==id)found=i;if(found<0)System.out.println("Student not found.");else if(choice==3){Student s=students.get(found);System.out.printf("%d: %s (%.2f)%%\n",s.id,s.name,s.marks);}else{students.remove(found);System.out.println("Student deleted.");}}
            else System.out.println("Choose a listed option.");
        }
        System.out.println("Goodbye.");
    }
}
