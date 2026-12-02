import java.util.Scanner;
public class QuizApplication {
 public static void main(String[]args){String[]questions={"Which keyword creates a class in Java?","Which data type stores true or false?","What is 5 + 3?"};String[][]options={{"1) class","2) method","3) object"},{"1) int","2) boolean","3) String"},{"1) 7","2) 8","3) 9"}};int[]answers={1,2,2};Scanner in=new Scanner(System.in);int score=0;for(int i=0;i<questions.length;i++){System.out.println("\n"+questions[i]);for(String option:options[i])System.out.println(option);System.out.print("Answer (1-3): ");if(!in.hasNextInt())break;int choice=in.nextInt();if(choice==answers[i]){score++;System.out.println("Correct.");}else System.out.println("Incorrect.");}System.out.println("Score: "+score+"/"+questions.length);}
}
