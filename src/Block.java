import java.awt.Color;
/**
 * class BLock encapsulates a Block abstraction which can be placed into a Gridworld style grid
 * You are expected to comment this class according to the style guide.
 * @author Serena
 * @version 3/5/25
*/
public class Block
{
    private MyBoundedGrid<Block> grid;
    private Location location;
    private Color color;
    /**
     * constructs a blue block, because blue is the greatest color ever!
     */
    public Block(Color c)
    {
        color = c;
        grid = null;
        location = null;
    }
    /**
     * Returns the color of the block
     * @return color
     */
    public Color getColor()
    {
        return color;
    }

    /**
     * Sets the color of a block to a new color
     * @param newColor the new color
     */
    public void setColor(Color newColor)
    {
        color = newColor;
    }

    /**
     * Returns the grid of the block
     * @return grid
     */
    public MyBoundedGrid<Block> getGrid()
    {
        return grid;
    }
    
    /**
     * Returns the location of the block
     * @return location
     */
    public Location getLocation()
    {
        return location;
    }
    
    /**
     * Removes the location from the grid and sets grid and location to null.
     */
    public void removeSelfFromGrid()
    {
        grid.remove(location);
        grid = null;
        location = null;
    }
    
    /**
     * Takes in a given grid and location and adds the block to that location. If there
     * was a block previously in that location, removes it by calling its removeSelfFromGrid().
     *
     * @param gr the new grid
     * @param loc the new location
     */
    public void putSelfInGrid(MyBoundedGrid<Block> gr, Location loc)
    {
        grid = gr;
        location = loc;
        if (grid.get(loc) != null)
        {
            Block prev = grid.remove(loc);
            prev.removeSelfFromGrid();
        }
        grid.put(location, this);
    }

    /**
     * Takes in a new location. Adds the block to the new location by removing it from its
     * current location in the grid, updating the location field, and calling
     * putSelfInGrid().
     *
     * @param newLocation the new location
     */
    public void moveTo(Location newLocation)
    {
        grid.remove(location);
        putSelfInGrid(grid, newLocation);
    }

    /**
     * Returns a string with the location and color of this block.
     *
     * @return string with location and color
     */
    public String toString()
    {
        return "Block[location=" + location + ",color=" + color + "]";
    }
}