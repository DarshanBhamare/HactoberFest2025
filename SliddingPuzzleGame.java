import java.util.*;

public class SlidingPuzzle {
    private int[][] board;
    private int size;
    private int emptyRow, emptyCol;
    private int moves = 0;
    private Scanner sc = new Scanner(System.in);

    public SlidingPuzzle(int size) {
        this.size = size;
        board = new int[size][size];
        initBoard();
        shuffleBoard();
    }

    private void initBoard() {
        int num = 1;
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                board[i][j] = num++;
            }
        }
        board[size-1][size-1] = 0; // empty space
        emptyRow = size-1;
        emptyCol = size-1;
    }

    private void shuffleBoard() {
        Random rand = new Random();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for(int i=0;i<1000;i++) {
            int dir = rand.nextInt(4);
            int newRow = emptyRow + dr[dir];
            int newCol = emptyCol + dc[dir];
            if(newRow>=0 && newRow<size && newCol>=0 && newCol<size) {
                board[emptyRow][emptyCol] = board[newRow][newCol];
                board[newRow][newCol] = 0;
                emptyRow = newRow;
                emptyCol = newCol;
            }
        }
    }

    private void printBoard() {
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                if(board[i][j]==0) System.out.print(" . ");
                else System.out.print(" " + board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Moves: " + moves);
    }

    private boolean isSolved() {
        int num = 1;
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                if(i==size-1 && j==size-1) return board[i][j]==0;
                if(board[i][j]!=num++) return false;
            }
        }
        return true;
    }

    public void play() {
        while(!isSolved()) {
            printBoard();
            System.out.print("Enter number to move: ");
            int num = sc.nextInt();
            boolean moved = moveTile(num);
            if(moved) moves++;
            else System.out.println("Invalid move! Try again.");
        }
        printBoard();
        System.out.println("Congratulations! Puzzle solved in " + moves + " moves!");
    }

    private boolean moveTile(int num) {
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                if(board[i][j]==num) {
                    if(Math.abs(emptyRow-i)+Math.abs(emptyCol-j)==1) {
                        board[emptyRow][emptyCol] = num;
                        board[i][j] = 0;
                        emptyRow = i;
                        emptyCol = j;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SlidingPuzzle game = new SlidingPuzzle(3); // 3x3 puzzle
        game.play();
    }
}
