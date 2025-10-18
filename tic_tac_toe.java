import java.util.*;
class tic_tac_toe{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean QuitTheGame=false;
          while(!QuitTheGame){
            System.out.println("Name of The first Contestant :");
            String a=sc.nextLine();
            System.out.println("Name of The Second Contestant :");
            String b=sc.nextLine();
            char[][] arr=new char[3][3];boolean MyTurn=true;
            for(int i=0;i<3;i++)
               { Arrays.fill(arr[i],' ');}
            System.out.println("Game started Between "+a+" and "+b);boolean Full=false;
            while(!DidHeWin(arr) && !Full){
                  System.out.println("The Current State of the Board:");
                  printGrid(arr);
                   int[] inp=MyTurn?(TakeInput(sc,a)):(TakeInput(sc,b));
                   char ch=MyTurn?'X':'O';
                   if(arr[inp[0]][inp[1]]!=' '){
                    System.out.println("Cell already taken! Try again.");
                    continue;
                    }
                    if(!IsValid(inp[0],inp[1])){
                        System.out.println("Enter The Correct Co-ordinates of the Grid");
                    continue;
                    }
                   arr[inp[0]][inp[1]]=ch;
                   MyTurn=!MyTurn;
                   Full=isFull(arr);
            }
            if(Full){
                System.out.println("Try again!,The game Has Been a Draw");
            }
            else
            System.out.println("Congratulations! "+(MyTurn?b:a)+" You Won");

            System.out.println("Do you Want to Play again (Y/N):");char cha=sc.next().charAt(0);
            QuitTheGame=(cha!='Y');
          }
        sc.close();
    }
    public static boolean isFull(char arr[][]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==' '){
                    return false;
                }
            }
        }
        return true;
    }
    public static int[] TakeInput(Scanner sc,String str){
        System.out.println(str+"'s Turn to Play:");
        int x=sc.nextInt();int y=sc.nextInt();
        return new int[]{x,y};
    }
    public static void printGrid(char[][] grid) {
    System.out.println("\n     0   1   2 ");
    System.out.println("   +---+---+---+");

    for(int i=0;i<3;i++){
        System.out.printf(" %d |", i);
        for(int j=0;j<3;j++){
            char ch=grid[i][j]==' ' ? ' ' :grid[i][j];
            System.out.printf(" %c |",ch);
        }
        System.out.println();
        System.out.println("   +---+---+---+");
    }
    System.out.println();
}

    public static boolean DidHeWin(char [][] arr) {
    for(int i=0;i<arr.length;i++){
        boolean isTrue=false;
        char c=arr[i][0];
        if(c==' ') continue; 
        for(int j=0;j<arr[i].length;j++){
            if(c!=arr[i][j]){
                isTrue=true;
                break;
            }
        }
        if(!isTrue) return true; 
    }

    for(int i=0;i<arr[0].length;i++) {
        boolean isTrue=false;
        char c=arr[0][i]; 
        if(c==' ') continue;
        for(int j=0;j<arr.length;j++){
            if(c!=arr[j][i]){
                isTrue=true;
                break;
            }
        }
        if(!isTrue) return true;
    }

    char ch=arr[0][0];
    boolean isTrue=false;
    if(ch != ' '){ 
        for(int i=0;i<arr.length;i++){
            if(ch!=arr[i][i]){
                isTrue = true;
                break;
            }
        }
        if(!isTrue) return true;
    }

    ch=arr[0][2]; isTrue=false;
    if(ch!=' '){
        for(int i=0;i<arr.length;i++){
            if(ch!=arr[i][2 - i]){
                isTrue=true;
                break;
            }
        }
        if(!isTrue) return true;
    }
    return false;
}
public static boolean IsValid(int x,int y){
    return x>=0 && x<=2 && y>=0 && y<=2;
}
        
}
