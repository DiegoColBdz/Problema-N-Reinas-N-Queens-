
public class Board {
    private class Square {
        private Integer qBlocker;
        private boolean hasQueen;
        
        public Square () {
            qBlocker = null;
            hasQueen = false;
        }
        public void setHasQueen(boolean hasQueen) {
            this.hasQueen = hasQueen;
        }
        public void setQBlocker (Integer elemnt) {
            qBlocker = elemnt;
        }
        public Integer getQBlocker () {
            return this.qBlocker;
        }
        public String toString () {
            if (qBlocker != null) {
                return "1";
            }
            else {
                return "0";
            }
        }
    }

    private Square[][] board;
    private int solutions;

    public Board (int N) {
        board = new Square[N][N];
        for (int i =0; i<N; i++ ) {
            for (int j = 0; j<N; j++) {
                board[i][j] = new Square();
            }
        }
        solutions = 0;
    }
    public int getSolutions () {
    	return this.solutions;
    }
    public boolean addQueen (int elemnt, int pos) {
        if (board[elemnt][pos].getQBlocker() == null) {
            for (int i = 0; i<board.length; i++) {
                if (board[elemnt][i].getQBlocker() == null) {
                    board[elemnt][i].setQBlocker(elemnt);
                }
            }
            for (int i = 0; i<board.length; i++) {
                if (board[i][pos].getQBlocker() == null) {
                    board[i][pos].setQBlocker(elemnt);
                }

            }
            int i = elemnt;
            int j = pos;
            while (i<board.length && j<board[0].length) {
                if (board[i][j].getQBlocker() == null) {
                    board[i][j].setQBlocker(elemnt);
                }

                i++;
                j++;
            }
            i = elemnt;
            j = pos;
            while (i>=0 && j>=0) {
                if (board[i][j].getQBlocker() == null) {
                    board[i][j].setQBlocker(elemnt);
                }
                i--;
                j--;
            }
            i = elemnt;
            j = pos;
            while (i<board.length && j>=0) {
                if (board[i][j].getQBlocker() == null) {
                    board[i][j].setQBlocker(elemnt);
                }                i++;
                j--;
            }
            i = elemnt;
            j = pos;
            while (i>=0 && j<board.length) {
                if (board[i][j].getQBlocker() == null) {
                    board[i][j].setQBlocker(elemnt);
                }                i--;
                j++;
            }
           board[elemnt][pos].setHasQueen(true);
           return true;
        }
        else {
            return false;
        }

    }
    public boolean removeQueen (int elemnt) {
        int pos = 0;
        while (pos< board[elemnt].length && !board[elemnt][pos].hasQueen) {
            pos++;
        }
        if (pos == board.length || board[elemnt][pos].getQBlocker() == null) {
            return false;
        }
        else {
            for (int i = 0; i<board.length; i++) {
                if (board[elemnt][i].getQBlocker() != null && board[elemnt][i].getQBlocker() == elemnt) {
                    board[elemnt][i].setQBlocker(null);
                }
            }
            for (int i = 0; i<board.length; i++) {
                if (board[i][pos].getQBlocker() != null && board[i][pos].getQBlocker() == elemnt) {
                    board[i][pos].setQBlocker(null);
                }
            }
            int i = elemnt;
            int j = pos;
            while (i<board.length && j<board[0].length) {
                if (board[i][j].getQBlocker() != null && board[i][j].getQBlocker() == elemnt) {
                    board[i][j].setQBlocker(null);
                }
                i++;
                j++;
            }
            i = elemnt;
            j = pos;
            while (i>=0 && j>=0) {
                if (board[i][j].getQBlocker() != null && board[i][j].getQBlocker() == elemnt) {
                    board[i][j].setQBlocker(null);

                }
                i--;
                j--;
            }
            i = elemnt;
            j = pos;
            while (i<board.length && j>=0) {
                if (board[i][j].getQBlocker() != null && board[i][j].getQBlocker() == elemnt) {
                    board[i][j].setQBlocker(null);
                }               
                i++;
                j--;
            }
            i = elemnt;
            j = pos;
            while (i>=0 && j<board[0].length) {
                if (board[i][j].getQBlocker() != null && board[i][j].getQBlocker() == elemnt) {
                    board[i][j].setQBlocker(null);
                }                
                i--;
                j++;
            }
           board[elemnt][pos].setHasQueen(false);
           return true;
        }
    }
    public void printQueens () {
        for (int i = 0; i<board.length; i++) {
            for (int j = 0; j<board.length; j++) {
                if (board[i][j].hasQueen) {
                    System.out.print("1  ");
                }
                else {
                    System.out.print("0  ");
                }
            }
            System.out.println("");
        }
    }
    public void printboard () {
        for (int i = 0; i<board.length; i++) {
            for (int j = 0; j<board.length; j++) {
                if (board[i][j].hasQueen) {
                    System.out.print("X  ");
                }
                else if (board[i][j].getQBlocker() != null) {
                    System.out.print(board[i][j].getQBlocker() + "  ");
                }
                else {
                    System.out.print("-  ");
                }
            }
            System.out.println("");
        }
    }
    public void solveNQueens () {
    	solveNQueens(0);
    }
    public void solveNQueens (int elemnt) {
        if (elemnt == board.length) {
            System.out.println("Solution:");
            printQueens();
            System.out.println("_______________");
            solutions++;
        } else {
            for (int i = 0; i<board.length; i++) {
                if (board[elemnt][i].getQBlocker() == null) {
                    addQueen(elemnt, i);
                    solveNQueens(elemnt + 1);
                    removeQueen(elemnt);
                } 
            }
        }
    }
	public static void main (String[] args) {
		Board b = new Board (8);
		b.solveNQueens();
		System.out.println(b.getSolutions());
	}
}

