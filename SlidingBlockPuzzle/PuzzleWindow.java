import javax.swing.JFrame;

/**
 * creates the Jframe for the SlidingBlockPuzzle panel
 */
public class PuzzleWindow{
    private JFrame MainFrame; 
    
    public PuzzleWindow(){
        MainFrame = new JFrame("Main Menu");
        MainFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        MainFrame.add(new SlidingBlockPuzzle());
        MainFrame.pack();
        MainFrame.setLocation(220, 0);
        MainFrame.setLayout(null);

        MainFrame.setVisible(true);

    }
    
}
