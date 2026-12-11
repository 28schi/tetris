import java.awt.*;

/**
 * Tetris Class creates a playable object of a tetris game in a 20x10 grid. The game follows the
 * regular rules of Tetris with 7 possible tetrads, each of which are capable of being rotated.
 *
 * @author Serena
 * @version 3/20/25
 */
public class Tetris implements ArrowListener
{
    MyBoundedGrid<Block> grid;
    BlockDisplay display;
    Tetrad activeTetrad;

    /**
     * Constructs a Tetris game with a grid 20x10 and a display for the grid. It then
     * adds a new tetrad to the game, which becomes the activeTetrad.
     */
    public Tetris()
    {
        grid = new MyBoundedGrid(20, 10);
        display = new BlockDisplay(grid);
        display.setArrowListener(this);
        activeTetrad = new Tetrad(grid);

        display.setTitle("Tetris");
        display.showBlocks();
    }

    /**
     * Creates a Tetris object and starts the game by calling play().
     *
     * @param args default
     */
    public static void main(String[] args)
    {
        Tetris tetris = new Tetris();
        tetris.play();
    }

    /**
     * Moves the current tetrad down one row.
     */
    @Override
    public void downPressed()
    {
        activeTetrad.translate(1, 0);
        display.showBlocks();

    }

    /**
     * Moves the current tetrad to the left one column.
     */
    @Override
    public void leftPressed()
    {
        activeTetrad.translate(0, -1);
        display.showBlocks();

    }

    /**
     * Moves the current tetrad to the right one column.
     */
    @Override
    public void rightPressed()
    {
        activeTetrad.translate(0, 1);
        display.showBlocks();

    }

    /**
     * Rotates the current tetrad 90 degrees clockwise.
     */
    @Override
    public void upPressed()
    {
        activeTetrad.rotate();
        display.showBlocks();
    }

    /**
     * Continuously moves the activeTetrad down one row while checking if the block has
     * reached the bottom and whether the player has lost. If the activeTetrad can no
     * longer move and the player hasn't lost, it creates a new tetrad at the top.
     */
    public void play()
    {
        boolean notLost = true;
        while (notLost)
        {
            try
            {
                //Pause for 1000 milliseconds.
                Thread.sleep(300);
                if (!activeTetrad.translate(1, 0))
                {
                    activeTetrad = new Tetrad(grid);
                    if (lost())
                    {
                        notLost = false;
                        System.out.println("You lost.");
                    }
                    clearCompletedRows();
                }
            }
            catch (InterruptedException e)
            {
                //ignore
            }
            display.showBlocks();
        }
    }


    /**
     * Checks whether a given row has been completed
     * precondition: 0 <= row < number of rows
     *
     * @param row the index of the row to check
     * @return true if row is completed, false otherwise
     */
    private boolean isCompletedRow(int row)
    {
        for (int col = 0; col<10;col++)
        {
            if (grid.get(new Location(row, col))==null)
            {
                return false;
            }
        }
        return true;
    }

    /**
     * precondition: 0 <= row < number of rows; given row is full of blocks
     * postcondition: Every block in the given row has been removed, and every
     * block above row has been moved down one row.
     *
     * @param row index of the row to clear
     */
    private void clearRow(int row)
    {
        for (int c = 0; c < 10; c++)
        {
            grid.get(new Location(row, c)).removeSelfFromGrid();
        }
        for (int r=row-1;r>=0;r--)
        {
            for (int c = 0; c<10; c++)
            {
                Block curr = grid.get(new Location(r, c));
                if (curr!=null)
                {
                    grid.remove(new Location(r, c));
                    curr.putSelfInGrid(grid, new Location(r+1, c));
                }
            }
        }
    }

    /**
     * Clears all rows in the game that are full.
     */
    private void clearCompletedRows()
    {
        for (int r=19; r>=0; r--)
        {
            if (isCompletedRow(r))
            {
                clearRow(r);
                r++;
            }
        }
    }

    /**
     * Checks whether the player has lost the game yet.
     * @return true if an active tetrad at the top of the grid cannot move down; false otherwise
     */
    private boolean lost()
    {
        if (!activeTetrad.translate(1, 0))
        {
            return true;
        }
        return false;
    }
}
