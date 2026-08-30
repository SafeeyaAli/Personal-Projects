import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.awt.event.ActionListener; 
import java.awt.event.ActionEvent;

/**
 * This class extends JPanel and draws an interactive board to play a block puzzle
 */
public class SlidingBlockPuzzle extends JPanel{

    private int numcount = 0;
    private JLabel counter = new JLabel(); 
    private JLabel winMessage = new JLabel();
    private SlidingBlockPuzzle here = this;
    private JButton reset = new JButton(); 
    
 
    private int[] blockPositions = { 350, 250, 150, 450, 250, 150, 150, 250, 150, 350, 350, 450, 250, 250 };
    private ArrayList<Shape> blockList = new ArrayList<>();
    private boolean[] gridState = {false, false, false, false, false, false, false, false, false, false, false, false};
    private boolean[] blockPressed = {false, false, false, false, false, false, false};
    private boolean blockEscaped;


    public SlidingBlockPuzzle(){
        super.setPreferredSize(new Dimension(800, 700));
        MouseMouseEvents cat = new MouseMouseEvents();
        this.addMouseListener(cat);

    }

    /**
     * This method paints the board, blocks, labels, and checks the win condition. 
     * returns nothing
     */
    @Override
    public void paintComponent(Graphics g){
        Graphics2D graphics = (Graphics2D) g;        
        super.paintComponent(g);

        graphics.drawRect(150, 150, 300,400);
        graphics.drawLine(250, 150, 250, 550);
        graphics.drawLine(350, 150, 350, 550);

        graphics.drawLine(150, 250, 450, 250);
        graphics.drawLine(150, 350, 450, 350);
        graphics.drawLine(150, 450, 450, 450);

        graphics.fillRect(100, 100, 400, 50);
        graphics.fillRect(100, 550, 400, 50);
        graphics.fillRect(100, 100, 50, 500);
        graphics.fillRect(450, 100, 50, 250);
        
        Blocks block1 = new Blocks(blockPositions[0]+ 5, blockPositions[1] + 5, true, false);
        Blocks block2 = new Blocks(blockPositions[2] + 5, blockPositions[3] + 5, true, true);
        Blocks block3 = new Blocks(blockPositions[4] + 5, blockPositions[5] + 5, false, false);
        Blocks block4 = new Blocks(blockPositions[6] + 5, blockPositions[7] + 5, false, false);
        Blocks block5 = new Blocks(blockPositions[6]+ 5, blockPositions[7] + 5, false, false);
        Blocks block6 = new Blocks(blockPositions[8] + 5, blockPositions[9] + 5, false, false);
        Blocks block7 = new Blocks(blockPositions[10] + 5, blockPositions[11] + 5, false, false);

        Blocks targetBlock = new Blocks(blockPositions[12] + 5, blockPositions[13] + 5, true);

        blockList.add(block1);
        blockList.add(block2);
        blockList.add(block3);
        blockList.add(block4);
        blockList.add(block5);
        blockList.add(block6);
        blockList.add(block7);
        blockList.add(targetBlock);

        for (Shape shape : blockList){
	        shape.draw(g) ;
        } 

        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetState();
                here.repaint();
            }
        });
        reset.setText("Reset Board");
        reset.setFont(new Font("Serif", Font.PLAIN, 24));
        super.add(reset);

        counter.setText("Move count: " + numcount);
        counter.setFont(new Font("Serif", Font.PLAIN, 24));
        if (blockEscaped) {
            winMessage.setText("You did it!! Congrats :)");
            winMessage.setFont(new Font("Serif", Font.PLAIN, 24));
        }
        super.add(winMessage);
        super.add(counter);
    }

/**
 * This method takes no parameters and returns nothing
 * resets the private variables of the class to all of its default parameters
 */
public void resetState(){
    numcount = 0;
    winMessage.setText("");;

    int[] blockPositions1 = { 350, 250, 150, 450, 250, 150, 150, 250, 150, 350, 350, 450, 250, 250 };
    blockPositions = blockPositions1;
    blockList = new ArrayList<>();
    boolean[] gridState1 = { false, false, false, false, false, false, false, false, false, false, false, false };
    gridState = gridState1; 
    boolean[] blockPressed1 = { false, false, false, false, false, false, false };
    blockPressed = blockPressed1;
    blockEscaped = false;
}

/**
 * This class extends mouseAdapter and overrides the mousePressed and mouseReleased methods 
 */
public class MouseMouseEvents extends MouseAdapter {

    /**
     * This method takes the MouseEvent arguments and returns nothing. 
     * Based on the position of the x and y coordinates of the mouse, the array blockPressed gets updated 
     */
    @Override
   public void mousePressed(MouseEvent event) {
        
        if(event.getX()>= blockPositions[0] && event.getX() <= blockPositions[0] +90){ 
            if (event.getY() >= blockPositions[1] && event.getY() <= blockPositions[1] + 190) { blockPressed[0] = true; }
        }

        if(event.getX()>= blockPositions[2] && event.getX() <= blockPositions[2] +190){ 
            if (event.getY() >= blockPositions[3] && event.getY() <= blockPositions[3] + 90) { blockPressed[1] = true; }
        }

        if(event.getX()>= blockPositions[4] && event.getX() <= blockPositions[4] +90){ 
            if (event.getY() >= blockPositions[5] && event.getY() <= blockPositions[5] + 90) { blockPressed[2] = true; }
        }
        if(event.getX()>= blockPositions[6] && event.getX() <= blockPositions[6] +90){ 
            if (event.getY() >= blockPositions[7] && event.getY() <= blockPositions[7] + 90) { blockPressed[3] = true; }
        }

        if(event.getX()>= blockPositions[8] && event.getX() <= blockPositions[8] +90){ 
            if (event.getY() >= blockPositions[9] && event.getY() <= blockPositions[9] + 90) { blockPressed[4] = true; }
        }

        if(event.getX()>= blockPositions[10] && event.getX() <= blockPositions[10] +90){ 
            if (event.getY() >= blockPositions[11] && event.getY() <= blockPositions[11] + 90) { blockPressed[5] = true; }
        }

        if(event.getX()>= blockPositions[12] && event.getX() <= blockPositions[12] +90){ 
            if (event.getY() >= blockPositions[13] && event.getY() <= blockPositions[13] + 190) { blockPressed[6] = true; }
        }
        Blocks.updateGridState(blockPositions, gridState);

        here.repaint();

        
   }

   /**
    * this method MouseEvent argument and returns nothing
    * based on the blockPressed array This method changes the blockPositions array to the corresponding grid position
    * checks of the target block is in the goal position and resets the blockPressed array. 
    */
   @Override
    public void mouseReleased(MouseEvent event) {
   
        int indexCounter = 0;
        Blocks.updateGridState(blockPositions, gridState);
        
        if(event.getX()>= 150 && event.getY() >= 150 && event.getY() <= 500 && event.getX() <= 450){
            for(int i = 0; i< blockPressed.length; i++){
                if (blockPressed[i] == true && (i==0 || i == 6) && Blocks.validMoveVertical(gridState, Blocks.nearestSquareX(event.getX(), event.getY()), Blocks.nearestSquareY(event.getX(), event.getY()), blockPositions[indexCounter], blockPositions[indexCounter +1]) ) {
                    blockPositions[indexCounter] = Blocks.nearestSquareX(event.getX(), event.getY());
                    blockPositions[indexCounter + 1] = Blocks.nearestSquareY(event.getX(), event.getY());
                    numcount++;
                }
                else if(blockPressed[i] == true 
                    && i==1 && Blocks.validMoveHorizontal(gridState, Blocks.nearestSquareX(event.getX(), event.getY()), Blocks.nearestSquareY(event.getX(), event.getY()), blockPositions[indexCounter], blockPositions[indexCounter +1])) {
                    blockPositions[indexCounter] = Blocks.nearestSquareX(event.getX(), event.getY());
                    blockPositions[indexCounter + 1] = Blocks.nearestSquareY(event.getX(), event.getY());
                    numcount++;
                }
                else if(blockPressed[i] && (i != 0&& i != 1 && i!= 6) && Blocks.validMove(gridState, Blocks.nearestSquareX(event.getX(), event.getY()), Blocks.nearestSquareY(event.getX(), event.getY()))){
                    blockPositions[indexCounter] = Blocks.nearestSquareX(event.getX(), event.getY());
                    blockPositions[indexCounter+1] = Blocks.nearestSquareY(event.getX(), event.getY());
                    numcount++;
                }
                indexCounter += 2;
                }

            blockList.clear();   
        }
        
        blockEscaped = Blocks.targetEscape(blockPositions[12], blockPositions[13]);
        Blocks.updateGridState(blockPositions, gridState);

        here.repaint();
   
        Arrays.fill(blockPressed, false);

    }
}

/**
 * Shape class for the draw method to create my own custom shapes 
 */
public abstract class Shape {
    public abstract void draw(Graphics g);
}

/**
 * this class created the different blocks with all of the block properties
 */
public class Blocks extends Shape{
    private boolean nonSquare;
    private int x;
    private int y;
    private boolean horizontal;
    private boolean targetBlock;


    /**
     * This method creates a square block with the specified parameters
     * @param x an int value to represent the x position
     * @param y an int value to represent the y position 
     * @param targetBlock a boolean value to make this block the target one
     */
    public Blocks(int x, int y, boolean targetBlock){
        this.x = x;
        this.y = y;
        this.targetBlock = targetBlock;
    }

    /**
     * This method creates a rectangular block with the specifiec parameters
     * @param x an int value to represent the x position
     * @param y an int value to represent the y position
     * @param nonSquare a boolean value to confirm its not a square
     * @param horizontal a boolean value to represent whether it's a horizontal rectangle or not
     */
    public Blocks(int x, int y, boolean nonSquare, boolean horizontal) {
        this.x = x;
        this.y = y;
        this.nonSquare = nonSquare;
        this.horizontal = horizontal;

    }

    /**
     * this method draws the square with the basic size and coloue
     */
    @Override
    public void draw(Graphics g) {
	    Graphics2D g2 = (Graphics2D) g ;

	    g2.setColor(Color.BLUE) ;
	    g2.setStroke(new BasicStroke(4)) ;

        if (nonSquare) {
            if(horizontal){ g2.fillRect(x, y, 190, 90) ;}
            else{g2.fillRect(x, y, 90, 190); }
        }
        else if(targetBlock){
            g2.setColor(Color.YELLOW);
            g2.fillRect(x, y, 90, 190);
        }
	    else {g2.fillRect(x, y, 90, 90) ; }
	}

    /**
     * thie method takes parameters and returns nothing. 
     * based on the blockPositions, the gridState is updated to true for where the blocks are
     * @param blockPositions - the array of block positions
     * @param gridState - the array representing the grid
     */
    public static void updateGridState(int[] blockPositions, boolean[] gridState){
        Arrays.fill(gridState, false);

        for(int i = 0; i<blockPositions.length; i+=2){
            
            if(blockPositions[i] == 150 && blockPositions[i+1] == 150){ gridState[0] = true; }
            if(blockPositions[i] == 250 && blockPositions[i+1] == 150){ gridState[1] = true; }
            if(blockPositions[i] == 350 && blockPositions[i+1] == 150){ gridState[2] = true; }
            if(blockPositions[i] == 150 && blockPositions[i+1] == 250){ gridState[3] = true; }
            if(blockPositions[i] == 250 && blockPositions[i+1] == 250){ gridState[4] = true; }
            if(blockPositions[i] == 350 && blockPositions[i+1] == 250){ gridState[5] = true; }
            if(blockPositions[i] == 150 && blockPositions[i+1] == 350){ gridState[6] = true; }
            if(blockPositions[i] == 250 && blockPositions[i+1] == 350){ gridState[7] = true; }
            if(blockPositions[i] == 350 && blockPositions[i+1] == 350){ gridState[8] = true; }
            if(blockPositions[i] == 150 && blockPositions[i+1] == 450){ gridState[9] = true; }
            if(blockPositions[i] == 250 && blockPositions[i+1] == 450){ gridState[10] = true; }
            if(blockPositions[i] == 350 && blockPositions[i+1] == 450){ gridState[11] = true; }
            if (i == 0 || i == 12){
                if(blockPositions[i] == 150 && blockPositions[i+1] == 150){ gridState[3] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 150){ gridState[4] = true; }
                if(blockPositions[i] == 350 && blockPositions[i+1] == 150){ gridState[5] = true; }
                if(blockPositions[i] == 150 && blockPositions[i+1] == 250){ gridState[6] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 250){ gridState[7] = true; }
                if(blockPositions[i] == 350 && blockPositions[i+1] == 250){ gridState[8] = true; }
                if(blockPositions[i] == 150 && blockPositions[i+1] == 350){ gridState[9] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 350){ gridState[10] = true; }
                if(blockPositions[i] == 350 && blockPositions[i+1] == 350){ gridState[11] = true; }

            }if(i==2){
                if(blockPositions[i] == 150 && blockPositions[i+1] == 150){ gridState[1] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 150){ gridState[2] = true; }
                if(blockPositions[i] == 150 && blockPositions[i+1] == 250){ gridState[4] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 250){ gridState[5] = true; }
                if(blockPositions[i] == 150 && blockPositions[i+1] == 350){ gridState[7] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 350){ gridState[8] = true; }
                if(blockPositions[i] == 150 && blockPositions[i+1] == 450){ gridState[10] = true; }
                if(blockPositions[i] == 250 && blockPositions[i+1] == 450){ gridState[11] = true;}
            }
        }
    }

    /**
     * This method takes 3 parameters and returns a boolean value
     * based on the x and y coordinates the method will return true if the intended grid square is open
     * @param gridState - the array which represents the grid
     * @param squareMoveToX - the x coordinate of the square to check
     * @param squareMoveToY - the y coordinate of the square to check
     * @return false if the square is occupied, otherwise true
     */
    public static boolean validMove( boolean[] gridState, int squareMoveToX, int squareMoveToY){

        if(squareMoveToX == 150 && squareMoveToY == 150){ return !gridState[0]; }
        if(squareMoveToX == 250 && squareMoveToY == 150){ return !gridState[1]; }
        if(squareMoveToX == 350 && squareMoveToY == 150){ return !gridState[2]; }
        if(squareMoveToX == 150 && squareMoveToY == 250){ return !gridState[3]; }
        if(squareMoveToX == 250 && squareMoveToY == 250){ return !gridState[4]; }
        if(squareMoveToX == 350 && squareMoveToY == 250){ return !gridState[5]; }
        if(squareMoveToX == 150 && squareMoveToY == 350){ return !gridState[6]; }
        if(squareMoveToX == 250 && squareMoveToY == 350){ return !gridState[7]; }
        if(squareMoveToX == 350 && squareMoveToY == 350){ return !gridState[8]; }
        if(squareMoveToX == 150 && squareMoveToY == 450){ return !gridState[9]; }
        if(squareMoveToX == 250 && squareMoveToY == 450){ return !gridState[10]; }
        if(squareMoveToX == 350 && squareMoveToY == 450){ return !gridState[11]; }

        return true;
    }

    /**
     * This method takes 5 parameters and returns a boolean value
     * based on the x and y coordinates the method will return true if the intended grid square is open ignoring the current position of the block
     * @param gridState - the array which represents the grid
     * @param squareMoveToX - the x coordinate of the square to check
     * @param squareMoveToY - the y coordinate of the square to check
     * @param currentX - the x coordinate of the current position of the block
     * @param currentY - the y coordinate of the current position of the block
     * @return true if the move is valid, false otherwise
     */
    public static boolean validMoveHorizontal( boolean[] gridState, int squareMoveToX, int squareMoveToY, int currentX, int currentY){

        if(squareMoveToX == 150 && squareMoveToY == 150){ 
            if(currentX == 250 && currentY == 150){
                return !gridState[0];
            }
            else return !(gridState[0] || gridState[1]); 
        }
        if(squareMoveToX == 250 && squareMoveToY == 150){ 
            if(currentX == 150 && currentY == 150){
                return !gridState[2];
            }
            else return !(gridState[1]|| gridState[2]); 
        }
        if(squareMoveToX == 150 && squareMoveToY == 250){ 
            if(currentX == 250 && currentY == 250){
                return !gridState[3];
            }
            else return !(gridState[3]|| gridState[4]); 
        }
        if(squareMoveToX == 250 && squareMoveToY == 250){ 
            if(currentX == 150 && currentY == 250){
                return !gridState[5];
            }
            else return !(gridState[4]|| gridState[5]); 
        }
        if(squareMoveToX == 150 && squareMoveToY == 350){ 
            if(currentX == 250 && currentY == 350){
                return !gridState[6];
            }
            else return !(gridState[6]|| gridState[7]); 
        }
        if(squareMoveToX == 250 && squareMoveToY == 350){ 
            if(currentX == 150 && currentY == 350){
                return !gridState[8];
            }
            else return !(gridState[7]|| gridState[8]); 
        }
        if(squareMoveToX == 150 && squareMoveToY == 450){ 
            if(currentX == 250 && currentY == 450){
                return !gridState[9];
            }
            else return !(gridState[9] || gridState[10]); 
        }
        if(squareMoveToX == 250 && squareMoveToY == 450){ 
            if(currentX == 150 && currentY == 450){
                return !gridState[11];
            }
            else return !(gridState[10] || gridState[11]); }

        return false;
    }

    /**
     * This method takes 5 parameters and returns a boolean value
     * based on the x and y coordinates the method will return true if the intended grid square is open ignoring the current position of the block
     * @param gridState - the array which represents the grid
     * @param squareMoveToX - the x coordinate of the square to check
     * @param squareMoveToY - the y coordinate of the square to check
     * @param currentX - the x coordinate of the current position of the block
     * @param currentY - the y coordinate of the current position of the block
     * @return true if the move is valid, false otherwise
     */
    public static boolean validMoveVertical( boolean[] gridState, int squareMoveToX, int squareMoveToY, int currentX, int currentY){

        if(squareMoveToX == 150 && squareMoveToY == 150){
            if(currentX == 150 && currentY == 250){
                return !(gridState[0]);
            } 
            else return !(gridState[0] || gridState[3]); 
        }
        if(squareMoveToX == 250 && squareMoveToY == 150){ 
            if(currentX == 250 && currentY == 250){
                return !(gridState[1]);
            }
            else return !(gridState[1]|| gridState[4]); }
        if(squareMoveToX == 350 && squareMoveToY == 150){ 
            if(currentX == 350 && currentY == 250){
                return !(gridState[2]);
            }
            else return !(gridState[2] || gridState[5]); }
        if(squareMoveToX == 150 && squareMoveToY == 250){ 
            if(currentX == 150 && currentY == 150){
                return !(gridState[6]);
            }
            else if(currentX == 150 && currentY == 350){
                return !(gridState[3]);
            }
            else return !(gridState[3]|| gridState[6]); }
        if(squareMoveToX == 250 && squareMoveToY == 250){ 
            if(currentX == 250 && currentY == 150){
                return !(gridState[7]);
            }
            else if(currentX == 250 && currentY == 350){
                return !(gridState[4]);
            }
            else return !(gridState[4]|| gridState[7]); }
        if(squareMoveToX == 350 && squareMoveToY == 250){ 
            if(currentX == 350 && currentY == 150){
                return !(gridState[8]);
            }
            else if(currentX == 350 && currentY == 350){
                return !(gridState[5]);
            }
            else return !(gridState[5]|| gridState[8]); }
        if(squareMoveToX == 150 && squareMoveToY == 350){ 
            if(currentX == 150 && currentY == 250){
                return !(gridState[9]);
            }
            else return !(gridState[6]|| gridState[9]); }
        if(squareMoveToX == 250 && squareMoveToY == 350){ 
            if(currentX == 250 && currentY == 250){
                return !(gridState[10]);
            }
            else return !(gridState[7]|| gridState[10]); }
        if(squareMoveToX == 350 && squareMoveToY == 350){ 
            if(currentX == 350 && currentY == 250){
                return !(gridState[11]);
            }
            else return !(gridState[8] || gridState[11]); }
        return false;
    }

    /**
     * This method takes 2 parameters for coordinates, and returns an int value
     * based on the x and y arguments, the method returns the top right corner of the current grid square 
     * @param X - the int x coordinate
     * @param Y - the int y coordinate
     * @return the x coordinate of the current grid points corner
     */
    public static int nearestSquareX(int X, int Y){

            if(X< 250 && Y < 250){ return 150; }
            if(X>=250 && X<350  && Y< 250){ return 250; }
            if(X>= 350 &&X <=450 && Y< 250){ return 350; }
            if(X < 250 && Y >= 250 && Y < 350){ return 150; }
            if(X >= 250 && X < 350 && Y >= 250 && Y < 350){ return 250; }
            if(X >= 350 && X <= 450 && Y >= 250 && Y < 350){ return 350; }
            if(X < 250 && Y >= 350 && Y < 450){ return 150; }
            if(X >= 250 && X <= 350 && Y >= 350 && Y < 450){ return 250; }
            if(X >= 350 && X <= 450 && Y >= 350 && Y < 450){ return 350; }
            if(X < 250 && Y >= 450){ return 150; }
            if(X >= 250 && X <= 350 && Y >= 450){ return 250; }
            if(X >= 350 && X <= 450 && Y >= 450){ return 350; }
        return X;
        
    }

    /**
     * This method takes 2 parameters for coordinates, and returns an int value
     * based on the x and y arguments, the method returns the top right corner of
     * the current grid square
     * @param X - the int x coordinate
     * @param Y - the int y coordinate
     * @return the Y coordinate of the current grid points corner
     */
    public static int nearestSquareY( int X, int Y){

            if(X< 250 && Y < 250){ return 150; }
            if(X>=250 && X<350  && Y< 250){ return 150; }
            if(X>= 350 &&X <=450 && Y< 250){ return 150; }
            if(X < 250 && Y >= 250 && Y < 350){ return 250; }
            if(X >= 250 && X < 350 && Y >= 250 && Y < 350){ return 250; }
            if(X >= 350 && X <= 450 && Y >= 250 && Y < 350){ return 250; }
            if(X < 250 && Y >= 350 && Y < 450){ return 350; }
            if(X >= 250 && X <= 350 && Y >= 350 && Y < 450){ return 350; }
            if(X >= 350 && X <= 450 && Y >= 350 && Y < 450){ return 350; }
            if(X < 250 && Y >= 450){ return 450; }
            if(X >= 250 && X <= 350 && Y >= 450){ return 450; }
            if(X >= 350 && X <= 450 && Y >= 450){ return 450; }
        return Y;
    }

    /**
     * This method takes coordinate parameters and returns a boolean 
     * checks to see if the value is the exit square of the grid
     * @param x - the int x coordinate
     * @param y - the int y coordinate 
     * @return - true if x and y are both 350, otherwise false
     */
    public static boolean targetEscape(int x, int y){
        return (x == 350 && y == 350);
        }
    }



}
