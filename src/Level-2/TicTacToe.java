import java.util.Scanner;

public class TicTacToe {
static char[][] board = new char[3][3];
static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {

    char playAgain;

    do {
        initializeBoard();
        playGame();

        System.out.print("\nDo you want to play again? (Y/N):");
        playAgain = Character.toUpperCase(sc.next().charAt(0));

    }
    while(playAgain=='Y');

    System.out.println("Thank you for playing!");
    sc.close();
}

static void initializeBoard() {

    for(int i=0;i<3;i++){
        for(int j =0;j<3;j++) {
            board[i][j] = '-';
        
        }
    }
}
static void displayBoard() {
    System.out.println();

    for(int i=0;i<3;i++) {
        for(int j=0;j<3;j++){
            System.out.print(board[i][j]+" ");
        }
        System.out.println();

    }
    System.out.println();

}
static void playGame(){

    char currentPlayer = 'X';
    int moves = 0;

    while (true) {
        displayBoard();
        System.out.println("player"+currentPlayer);

        System.out.print("Enter row (0-2):");
        int row = sc.nextInt();

        System.out.print("Enter column (0-2):");
        int col = sc.nextInt();

        if(row<0||row>2||col<0||col>2) {
            System.out.println("Cell already occupied! Try again.");
            continue;

        }
        if (board[row][col] !='-') {
            System.out.println("Cell already accupied! Try again.");
            continue;
        }

    

        board[row][col] = currentPlayer;
        moves++;  
              
        if(checkWinner(currentPlayer)) {
            displayBoard();
            System.out.println("Player" + currentPlayer + "Wins!");
            break;

        }

        if(moves==9){
            displayBoard();
            System.out.println("Match Draw!");
            break;
        }
        if (currentPlayer=='X') 
            currentPlayer='O';
        else
            currentPlayer='X';

            
        }
    }
    static boolean checkWinner(char player) {
        for(int i=0;i<3;i++) {
            if (board[i][0]==player &&
                board[i][1]==player &&
                board[i][2]==player)
                return true;

                if (board[0][i]==player &&
                    board[1][i]==player &&
                    board[2][i]==player) 
                    return true;
                }

                if (board[0][0]==player &&
                    board[1][1]==player &&
                    board[2][2]==player)
                    return true;

                    if (board[0][2]==player &&
                        board[1][1]==player &&
                        board[2][0]==player) 
                        return true;

                        return false;
                        
                    }
                    
                }
                    
                
