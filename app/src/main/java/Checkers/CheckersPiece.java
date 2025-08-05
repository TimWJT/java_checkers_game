// General Description
// Package: Checkers
// Purpose: Represents a single piece in the checkers game, holding information about the piece's color ('w' for white, 'b' for black) and its position on the board.
// Methods:
// Constructors to set the piece's color.
// getColour() and setPosition(Cell p) for accessing and updating the piece's color and position.
// getPosition() for retrieving the current position.
// getAvailableMoves(Cell[][] board) (not implemented) intended to calculate possible moves.
// capture() and promote() methods (not fully implemented) for handling captures and promotions of pieces.
// draw(App app) for drawing the piece on the board using Processing methods.

package Checkers;

import java.util.HashSet;
import java.util.Set;

public class CheckersPiece {

	// The color of the checkers piece ('w' for white, 'b' for black)
	private char colour;

	// The current position of the piece on the board
	private Cell position;

	// Constructor: Initializes a new piece with a given color
	public CheckersPiece(char c) {
		this.colour = c;
	}

	// Returns the color of the piece
	public char getColour() {
		return this.colour;
	}

	// Sets the position of the piece to a given cell
	public void setPosition(Cell p) {
		this.position = p;
	}

	// Returns the current position of the piece
	public Cell getPosition() {
		return this.position;
	}



	
	public Set<Cell> getAvailableMoves(Cell[][] board) {
		//TODO: Get available moves for this piece depending on the board layout, and whether this piece is a king or not
		//How to record if the move is a capture or not? Maybe make a new class 'Move' that stores this information, along with the captured piece?
		
        Set<Cell> availableMoves = new HashSet<>();

        // Get the current position of the piece
        int currentX = this.position.getX();
        int currentY = this.position.getY();

        
        // if the piece is white
        if (this.colour == 'w' || this.colour == 'W' || this.colour == 'B') {
            // Example: check if the cell diagonally down-right is empty and within bounds
            if (currentX < 7 && currentY < 7 && board[currentY + 1][currentX + 1].getPiece() == null) {
                availableMoves.add(board[currentY + 1][currentX + 1]);
            }
            // diag down left
            if (currentX > 0 && currentY < 7 && board[currentY + 1][currentX - 1].getPiece() == null) {
                availableMoves.add(board[currentY + 1][currentX - 1]);
            }

			// // jump over  piece diag down right
			if (currentX < 6 && currentY < 6 &&  board[currentY + 1][currentX + 1].getPiece() != null &&
				board[currentY + 2][currentX + 2].getPiece() == null ) {
				
					//capture black piece
				// if (board[currentY + 1][currentX + 1].getPiece().getColour() == 'b') {
				// 	setCapturedPieceCell(board[currentY + 1][currentX + 1]);

				// }
                availableMoves.add(board[currentY + 2][currentX + 2]);
            }
			// // jump over own piece diag down left
			if (currentX > 1 && currentY < 6 && board[currentY + 1][currentX - 1].getPiece() != null && 
				board[currentY + 2][currentX - 2].getPiece() == null) {

				//capture black piece
				// if (board[currentY + 1][currentX - 1].getPiece().getColour() == 'b') {
				// 	setCapturedPieceCell(board[currentY + 1][currentX - 1]);

				// }
                availableMoves.add(board[currentY + 2][currentX - 2]);
            }


        } 
        //  if the piece is black 
        if (this.colour == 'b' || this.colour == 'W' || this.colour == 'B') {
            // check if diagonally up-left is empty and within bounds
            if (currentX > 0 && currentY > 0 && board[currentY - 1][currentX - 1].getPiece() == null) {
                availableMoves.add(board[currentY - 1][currentX - 1]);
            }

            // diag up right
            if (currentX < 7 && currentY > 0 && board[currentY - 1][currentX + 1].getPiece() == null) {
                availableMoves.add(board[currentY - 1][currentX + 1]);
            }

			// jump over own piece diag up left
			if (currentX > 1 && currentY > 1 &&  board[currentY - 1][currentX - 1].getPiece() != null &&
				board[currentY - 2][currentX - 2].getPiece() == null) {

				//capture white piece
				// if (board[currentY - 1][currentX - 1].getPiece().getColour() == 'w') {
				// 	setCapturedPieceCell(board[currentY - 1][currentX - 1]);
				// 	System.out.println("captured white using diag left");

				// }
                availableMoves.add(board[currentY - 2][currentX - 2]);
            }
			// // jump over own piece diag up right
			if (currentX < 6 && currentY > 1 && board[currentY - 1][currentX + 1].getPiece() != null && 
				board[currentY - 2][currentX + 2].getPiece() == null) {

				//capture white piece diag right
				// if (board[currentY - 1][currentX + 1].getPiece().getColour() == 'w') {
				// 	setCapturedPieceCell(board[currentY - 1][currentX + 1]);

				// }
                availableMoves.add(board[currentY - 2][currentX + 2]);
            }

        }
        return availableMoves;
    }
	

	// public void setCapturedPieceCell(Cell indicatedCell) {
	// 	this.capturedPieceCell = indicatedCell;
	// }
	// public Cell getCapturedPieceCell() {
	// 	return capturedPieceCell;
	// }

	public void capture() {
		this.position.setPiece(null);
	}
	
	public void promote() {
		//promote this piece
		this.colour = Character.toUpperCase(this.colour);
	}
	
	// Draws the piece on the board using the Processing library.
    // This method takes an instance of the App class, which extends PApplet from Processing, to access drawing methods.
	public void draw(App app)
	{
		// Set the stroke weight for the outline of the piece
		app.strokeWeight(5.0f);

		if (colour == 'w') {
			// White piece
			app.fill(255); // white fill
			app.stroke(0); // black stroke
			
		} else if (colour == 'b') {
		    // Black piece
			app.fill(0); // black fill
			app.stroke(255);// white stroke
		} else if (colour == 'W') {
			app.fill(255); // white fill
			app.stroke(0); // black stroke
			// app.strokeWeight(2.5f);
			// app.stroke(100);
		} else if (colour == 'B') {
		    // Black piece
			app.fill(0); // black fill
			app.stroke(255);// white stroke
			// app.strokeWeight(2.5f);
			// app.stroke(100);
		}

		// Draw the piece as an ellipse (circle) at the piece's position, adjusting the coordinates based on the cell size
		// The method elipse takes 4 parameters
		// Syntax:  ellipse(a, b, c, d)	
		// Parameters
		// a	(float)	x-coordinate of the ellipse
		// b	(float)	y-coordinate of the ellipse
		// c	(float)	width of the ellipse by default
		// d	(float)	height of the ellipse by default
		app.ellipse(position.getX()*App.CELLSIZE + App.CELLSIZE/2, position.getY()*App.CELLSIZE + App.CELLSIZE/2, App.CELLSIZE*0.8f, App.CELLSIZE*0.8f);
		// Disable the stroke for subsequent drawings
		if (colour == 'W') {
			app.ellipse(position.getX()*App.CELLSIZE + App.CELLSIZE/2, position.getY()*App.CELLSIZE + App.CELLSIZE/2, App.CELLSIZE*0.4f, App.CELLSIZE*0.4f);
		}
		if (colour == 'B') {
			app.ellipse(position.getX()*App.CELLSIZE + App.CELLSIZE/2, position.getY()*App.CELLSIZE + App.CELLSIZE/2, App.CELLSIZE*0.4f, App.CELLSIZE*0.4f);
		}
		app.noStroke();
	}
}