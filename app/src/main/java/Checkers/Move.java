package Checkers;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Move {


    // Constructor that accepts a HashMap of available moves
    public Move() {

    }

    public void movePiece(CheckersPiece currentSelectedPiece, Cell targetCell, Cell[][] board) {

        // int currentX = currentSelectedPiece.getPosition().getX();
        // int currentY = currentSelectedPiece.getPosition().getY();
        // int targetX = targetCell.getX();
        // int targetY = targetCell.getY();

        // char colour = currentSelectedPiece.getColour();
        Cell currentCell = currentSelectedPiece.getPosition();

        capturePiece(currentCell, targetCell, board);



        targetCell.setPiece(currentSelectedPiece);
        currentCell.setPiece(null);

        


        //check promotion

        if (currentSelectedPiece.getColour() == 'w' && currentSelectedPiece.getPosition().getY() == 7) {
            currentSelectedPiece.promote();
            System.out.println("( " + currentSelectedPiece.getPosition().getX() + ", " 
            + currentSelectedPiece.getPosition().getY() + " ) has been promoted to "
            + currentSelectedPiece.getColour());
        } else if (currentSelectedPiece.getColour() == 'b' && currentSelectedPiece.getPosition().getY() == 0) {
            currentSelectedPiece.promote();
            System.out.println("( " + currentSelectedPiece.getPosition().getX() + ", " 
            + currentSelectedPiece.getPosition().getY() + " ) has been promoted to "
            + currentSelectedPiece.getColour());
        }

    }

    public void capturePiece(Cell currentCell, Cell targetCell, Cell[][] board) {
        int captorX = currentCell.getX();
        int captorY = currentCell.getY();

        int targetX = targetCell.getX();
        int targetY = targetCell.getY();

        //captive cells
        int captiveX = (captorX + targetX)/2;
        int captiveY = (captorY + targetY)/2;

        Cell captiveCell = board[captiveY][captiveX];

        //checks if there even is a capture
        if (captiveCell.getPiece() == null) {
            return;
        }
        
        //checks if captive square isnt same team
        if (Character.toLowerCase(captiveCell.getPiece().getColour()) != Character.toLowerCase(currentCell.getPiece().getColour())) {
            captiveCell.getPiece().capture();
        }
    }
}