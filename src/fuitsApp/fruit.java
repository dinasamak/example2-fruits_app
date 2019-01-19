package fuitsApp;

import java.util.ArrayList;

/**
 * Represents a fruit with a name and a list of associated colors.
 * Used in the fruit dictionary application to store and retrieve fruit data.
 */
public class fruit {

    // Name of the fruit
    private String fruitName = new String();

    // List of colors associated with the fruit
    private ArrayList<String> fruitColors = new ArrayList<String>();

    /**
     * Gets the name of the fruit.
     *
     * @return the fruit name
     */
    public String getFruitName() {
        return fruitName;
    }

    /**
     * Sets the name of the fruit.
     *
     * @param fruitName the name to set
     */
    public void setFuitName(String fruitName) {
        this.fruitName = fruitName;
    }

    /**
     * Gets the list of colors associated with the fruit.
     *
     * @return list of fruit colors
     */
    public ArrayList<String> getFruitColors() {
        return fruitColors;
    }

    /**
     * Sets the list of colors for the fruit.
     *
     * @param fruitColors the list of colors to set
     */
    public void setFruitColors(ArrayList<String> fruitColors) {
        this.fruitColors = fruitColors;
    }

    /**
     * Adds a single color to the fruit's color list.
     *
     * @param color the color to add
     */
    public void addColor(String color) {
        fruitColors.add(color);
    }
}
