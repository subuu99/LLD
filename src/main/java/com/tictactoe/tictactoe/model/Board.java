package com.tictactoe.tictactoe.model;

public class Board {
    String[][] board;

    public Board(int N){
        board = new String[N][N];
        for (String[] strings: board){
            for (int j=0; j<N; j++){
                strings[j] = "";
            }
        }
    }

    public void printBoard(){
        for (String[] strings : board) {
            for (int j = 0; j < board.length; j++) {
                System.out.println(strings[j] + " ");
            }
            System.out.println();
        }
    }

    public void setPosition(int x, int y, String symbol){
        board[x][y] = symbol;
    }

    public String getPosition(int x, int y){
        return board[x][y];
    }

    public String[][] getBoard(){
        return board;
    }
}
