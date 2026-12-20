import java.util.Random;
import java.util.Scanner;

class TicTacToe01
{
	static char board[][] ; // two dimensional array declared.
	
	public TicTacToe01()  // Constructor.
	{
		board = new char [3][3]; // rows & column
		initBoard();             // for initialize the board , after creation
	}
	
	void initBoard()  // for remove default value and create space for O or X.
	{
		for (int i=0; i<board.length; i++) 
		{
			for (int j=0; j<board[i].length; j++) 
			{
				board[i][j] = ' ';
			}
		}
	}
	
	static void dispBoard() 

	{
		System.out.println("----------------");
		for (int i=0; i<board.length; i++) 
		{
			System.out.print("| "); // for 1st lest side vertical line 
			for (int j=0; j<board[i].length; j++) 
			{
				System.out.print(board[i][j] + "  | ");  // for 2nd and go on vertical line in a row
			}
			System.out.println();
			System.out.println("----------------");// for 2nd row
		}
	}

	
	static void placeMark(int row, int col, char mark) 
	{
		if(row >=0 && row <=2 && col >=0 && col <=2) {
			
		board [row][col] = mark;
		}
		else {
			System.out.println("Invalid Position");
		}
	}

	static boolean checkColWin()
	{
		for(int j=0; j<=2; j++) 
		{
			if(board[0][j] != ' ' &&	board[0][j] == board[1][j] && board[1][j] == board[2][j])
			{
				return true;
			}
		}
		return false;
	}
	
	static boolean checkRowWin()
	{
		for(int i=0; i<=2 ; i++ )
		{
			if(board[i][0] != ' ' &&     board[i][0] == board[i][1] && board[i][1] == board[i][2])
			{
				return true;
			}
		}
		return false;
	}

	
	static boolean checkDiagWin()
	{
		if(board[0][0] != ' ' &&	board[0][0] == board[1][1] && board[1][1] == board[2][2]
				|| board[0][2] != ' ' &&	board[0][2] == board[1][1] && board[1][1] == board[2][0] )
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}


class HumanPlayer01
{
	String name;
	char mark;
	
	HumanPlayer01(String name, char mark)
	{
		this.name = name;
		this.mark = mark;
	}
	
	void makemove()
	{
		Scanner scan = new Scanner(System.in);
		int row, col;
		do 
		{
			System.out.println("Enter the Row and Col");
			row = scan.nextInt();
			col = scan.nextInt();
		}while(! isValidMove(row, col));
		
		TicTacToe.placeMark(row, col, mark);
	}
	
	boolean isValidMove(int row, int col)
	{
		if(row >= 0 && row <=2 && col >=0 && col <= 2)      // check move in the boundary
		{
			if(TicTacToe.board[row][col] == ' ' )
			{
				return true;
			}
		}
		return false;
	}
}


class AIPlayer01
{
	String name;
	char mark;
	
	AIPlayer01(String name, char mark)
	{
		this.name = name;
		this.mark = mark;
	}
	
	void makemove()
	{
		Scanner scan = new Scanner(System.in);
		int row, col;
		do 
		{
			Random r = new Random();   // In Java In-Built Class name is Random, give us random value.
			row = r.nextInt(3);        // 3 for the value 1 2 3 but 3 is not included.
			col = r.nextInt(3);
		}while(! isValidMove(row, col));
		
		TicTacToe.placeMark(row, col, mark);
	}
	
	boolean isValidMove(int row, int col)
	{
		if(row >= 0 && row <=2 && col >=0 && col <= 2)      // check move in the boundary
		{
			if(TicTacToe.board[row][col] == ' ' )
			{
				return true;
			}
		}
		return false;
	}
}




public class LaunchGame01 {

	public static void main(String[] args) {
		
		TicTacToe t = new TicTacToe();
		
		HumanPlayer p1 = new HumanPlayer("Prince", 'X');
		AIPlayer p2 = new AIPlayer("AI", 'O');
		
		HumanPlayer cp;
		cp = p1;
		
		while(true)
		{
			System.out.println(cp.name + "turn");
			cp.makemove();
			
			TicTacToe.dispBoard();
			
			if(TicTacToe.checkColWin() || TicTacToe.checkRowWin() || TicTacToe.checkDiagWin())
			{
				System.out.println(cp.name + " has Won");
				break;
			}
			else
			{
				if(cp == p1 )
				{
					cp = p2;   // Now here is problem occur, 
					// Actually p1 belong to other class and p2 belong to other class, So pointer(cp) not able to point the player.
					// then the further concept of Inheritance is required.
				}
				else 
				{
					cp = p1;
				}
			}
		}
		
		
		
		//t.dispBoard();
		
		/*t.placeMark(0, 2, 'X');
		t.placeMark(1, 0, 'O');
		t.placeMark(1, 1, 'X');
		t.placeMark(2, 1, 'O');
		t.placeMark(2, 0, 'X');
		*/
		
		/*
		t.dispBoard();
		System.out.println(t.checkColWin());
		System.out.println(t.checkRowWin());
		System.out.println(t.checkDiagWin());
		*/
	}

}
