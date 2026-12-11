import java.util.ArrayList;

/**
 * MyBoundedGrid class created a 2d grid object that keeps track of elements in the grid.
 *
 * @param <E> generic param type
 * @author Serena Chi
 * @version 3/5/25
 */
public class MyBoundedGrid<E>
{
    int row;
    int col;
    Object[][] grid;

    /**
     * Takes in param for row and column and creates a grid of that size.
     * @param r rows
     * @param c columns
     */
    public MyBoundedGrid(int r, int c)
    {
        row = r;
        col = c;
        grid = new Object[r][c];
    }

    /**
     * Returns the number of rows in the grid
     * @return row
     */
    public int getNumRows()
    {
        return row;
    }

    /**
     * Returns the number of columns in the grid
     * @return col
     */
    public int getNumCols()
    {
        return col;
    }

    /**
     * Checks whether a given location is within the bounds of the grid. Both coordinates
     * must be greater or equal to 0.
     * @param loc the location
     * @return true if within bounds; false otherwise
     */
    public boolean isValid(Location loc)
    {
        return loc.getRow()>=0 && loc.getCol()>=0 && loc.getRow()<row && loc.getCol()<col;
    }

    /**
     * Checks whether the given location is valid. If so, adds the given value into
     * the location.
     * @param loc the location to put the object in
     * @param obj the value
     * @return the value originally at that location
     */
    public E put(Location loc, E obj)
    {
        if (isValid(loc))
        {
            E temp = (E) grid[loc.getRow()][loc.getCol()];
            grid[loc.getRow()][loc.getCol()] = obj;
            return temp;
        }
        throw new RuntimeException("Location not valid.");
    }

    /**
     * Returns the value at a given location
     * @param loc the location
     * @return value at loc
     */
    public E get(Location loc)
    {
        return (E) grid[loc.getRow()][loc.getCol()];
    }

    /**
     * Removes the value at a given location
     * @param loc the location
     * @return the value originally at that location
     */
    public E remove(Location loc)
    {
        E temp = get(loc);
        grid[loc.getRow()][loc.getCol()] = null;
        return temp;
    }

    /**
     * Creates an ArrayList with all the occupied locations within the grid.
     * @return ArrayList of occupied locations
     */
    public ArrayList<Location> getOccupiedLocations()
    {
        ArrayList<Location> res = new ArrayList<Location>();
        for (int r = 0; r<grid.length; r++)
        {
            for (int c = 0; c<grid[0].length; c++)
            {
                if (grid[r][c]!=null)
                {
                    res.add(new Location(r, c));
                }
            }
        }
        return res;
    }
}
