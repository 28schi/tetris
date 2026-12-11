import java.awt.*;
import java.util.concurrent.Semaphore;

/**
 * Creates a Tetrad object that randomly creates one of the 7 types of tetrads
 * in Tetris: I, T, O, L, J, S, and Z.Contains methods to manipulate the object,
 * such as translating and rotating it.
 *
 * @author Serena
 * @version 3/17/25
 */
public class Tetrad
{
    private Block[] blocks;
    private MyBoundedGrid<Block> grid;
    private Semaphore lock;

    /**
     * Randomly constructs one of the seven tetrads and positions them in the middle of
     * the top of the grid.
     *
     * @param gr the grid the blocks will be in
     */
    public Tetrad(MyBoundedGrid<Block> gr)
    {
        grid = gr;
        int type = (int) (Math.random()*7);
        blocks = new Block[4];
        lock = new Semaphore(1, true);
        Location[] locs = new Location[4];
        if (type==0)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.RED);
            }

            locs[0] = new Location(0, 4);
            locs[1] = new Location(0, 3);
            locs[2] = new Location(0, 5);
            locs[3] = new Location(0, 6);
        }
        if (type==1)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.GRAY);
            }
            locs[0] = new Location(0, 4);
            locs[1] = new Location(0, 3);
            locs[2] = new Location(0, 5);
            locs[3] = new Location(1, 4);
        }
        if (type==2)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.CYAN);
            }
            locs[0] = new Location(0, 5);
            locs[1] = new Location(0, 4);
            locs[2] = new Location(1, 4);
            locs[3] = new Location(1, 5);
        }
        if (type==3)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.YELLOW);
            }
            locs[0] = new Location(1, 4);
            locs[1] = new Location(0, 4);
            locs[2] = new Location(2, 4);
            locs[3] = new Location(2, 5);
        }
        if (type==4)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.MAGENTA);
            }
            locs[0] = new Location(0, 5);
            locs[1] = new Location(1, 5);
            locs[2] = new Location(2, 5);
            locs[3] = new Location(2, 4);
        }
        if (type==5)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.BLUE);
            }
            locs[0] = new Location(0, 4);
            locs[1] = new Location(0, 5);
            locs[2] = new Location(1, 4);
            locs[3] = new Location(1, 3);
        }
        if (type==6)
        {
            for (int i=0; i<4; i++)
            {
                blocks[i] = new Block(Color.GREEN);
            }
            locs[0] = new Location(0, 5);
            locs[1] = new Location(0, 4);
            locs[2] = new Location(1, 5);
            locs[3] = new Location(1, 6);
        }

        addToLocations(grid, locs);
    }

    /**
     * Adds the locations of each block in the tetrad to a given grid.
     *
     * @precondition    blocks are not in any grid
     *                  locs.length = 4.
     * @postcondition   The locations of blocks match locs, and blocks have been put in the grid.
     *
     * @param gr    the grid to add the locations to
     * @param locs  the locations of each block
     */
    private void addToLocations(MyBoundedGrid<Block> gr,
                                Location[] locs)
    {
        for (int i=0; i<4; i++)
        {
            blocks[i].putSelfInGrid(grid, locs[i]);
        }
    }

    /**
     * Removes all the blocks of the tetrad from the grid.
     * precondition: Blocks are in the grid.
     *
     * @return old locations of blocks
     */
    private Location[] removeBlocks()
    {
        Location[] locs = new Location[4];
        for (int i=0; i<4; i++)
        {
            if (blocks[i]!=null)
            {
                locs[i] = blocks[i].getLocation();
                blocks[i].removeSelfFromGrid();
            }
        }
        return locs;
    }

    /**
     * Checks whether given locations are empty within a given grid.
     *
     * @param gr the grid
     * @param locs the locations within the grid to check
     * @return true if each of locs is valid and empty in grid; false otherwise
     */
    private boolean areEmpty(MyBoundedGrid<Block> gr,
                             Location[] locs)
    {
        for (Location loc : locs)
        {
            if (!gr.isValid(loc) || gr.get(loc)!=null)
            {
                return false;
            }
        }
        return true;
    }

    /**
     * Attempts to move this tetrad deltaRow rows down and deltaCol columns to the right,
     * if those positions are valid and empty.
     *
     * @param deltaRow number of rows down
     * @param deltaCol number of columsn to the right
     * @return returns true if successful and false otherwise.
     */
    public boolean translate(int deltaRow, int deltaCol)
    {
        try
        {
            lock.acquire();
            Location[] locs = new Location[4];
            Location[] old = removeBlocks();
            for (int i = 0; i < 4; i++)
            {
                locs[i] = new Location(old[i].getRow() + deltaRow,
                        old[i].getCol() + deltaCol);
            }
            if (areEmpty(grid, locs))
            {
                addToLocations(grid, locs);
                return true;
            }
            addToLocations(grid, old);
            return false;
        }
        catch (InterruptedException e)
        {
            return false;
        }
        finally
        {
            lock.release();
        }

    }

    /**
     * Rotates the tetrad 90 degrees clockwise about its center if the positions
     * are empty and valid.
     *
     * @return true if successful, false otherwise
     */
    public boolean rotate()
    {
        try
        {
            lock.acquire();
            Location[] locs = new Location[4];
            Location[] old = removeBlocks();
            for (int i = 0; i < 4; i++)
            {
                locs[i] = new Location(old[0].getRow()
                        - old[0].getCol() + old[i].getCol(),
                        old[0].getRow()
                                + old[0].getCol() - old[i].getRow());
            }
            if (areEmpty(grid, locs))
            {
                addToLocations(grid, locs);
                return true;
            }
            addToLocations(grid, old);
            return false;
        }
        catch (InterruptedException e)
        {
            return false;
        }
        finally
        {
            lock.release();
        }
    }
}
