import java.util.Scanner;
public class TicTacToe {
 static boolean won(char[]b,char p){int[][]lines={{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};for(int[]l:lines)if(b[l[0]]==p&&b[l[1]]==p&&b[l[2]]==p)return true;return false;}
 static void show(char[]b){for(int r=0;r<3;r++)System.out.println(" "+b[3*r]+" | "+b[3*r+1]+" | "+b[3*r+2]+(r<2?"\n---+---+---":""));}
 public static void main(String[]args){Scanner in=new Scanner(System.in);char[]b={'1','2','3','4','5','6','7','8','9'};char p='X';for(int turn=0;turn<9;turn++){show(b);System.out.print("Player "+p+", choose square 1-9: ");if(!in.hasNextInt())return;int pos=in.nextInt()-1;if(pos<0||pos>8||b[pos]=='X'||b[pos]=='O'){System.out.println("Invalid or occupied square.");turn--;continue;}b[pos]=p;if(won(b,p)){show(b);System.out.println("Player "+p+" wins!");return;}p=p=='X'?'O':'X';}show(b);System.out.println("Draw.");}
}
