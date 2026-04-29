import java.util.*;

public class Main {
    static boolean isHumanTurn = true, gameOver = false;
    static char[][] b = {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (!gameOver) {
            print();

            if (isHumanTurn) move(sc, 'X');
            else move(sc, 'O');

            if (win()) {
                print();
                System.out.println((isHumanTurn ? "Human" : "Computer") + " wins");
                gameOver = true;
            } else if (draw()) {
                print();
                System.out.println("Draw");
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn; // switch turn
            }
        }
    }

    static void move(Scanner sc, char p) {
        int r = (int)(Math.random()*3), c = (int)(Math.random()*3);
        if (p == 'X') {
            System.out.print("Row Col: ");
            r = sc.nextInt(); c = sc.nextInt();
        }
        if (b[r][c]==' ') b[r][c]=p;
        else move(sc, p);
    }

    static boolean win() {
        char p = isHumanTurn ? 'X':'O';
        for(int i=0;i<3;i++)
            if((b[i][0]==p&&b[i][1]==p&&b[i][2]==p)||(b[0][i]==p&&b[1][i]==p&&b[2][i]==p))
                return true;
        return (b[0][0]==p&&b[1][1]==p&&b[2][2]==p)||(b[0][2]==p&&b[1][1]==p&&b[2][0]==p);
    }

    static boolean draw() {
        for(char[] r:b) for(char c:r) if(c==' ') return false;
        return true;
    }

    static void print() {
        for(char[] r:b) System.out.println(Arrays.toString(r));
        System.out.println();
    }
}