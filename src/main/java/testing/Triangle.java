
package testing;

/**
 * Represents a triangle with three side lengths.
 * Provides classification, calculation and copying methods.
 *
 * @author mdixon
 */
public class Triangle {

    private int sideA;
    private int sideB;
    private int sideC;

    /**
     * Default constructor.
     * Creates an equilateral triangle with sides of length 1.
     */
    public Triangle() {
        this(1, 1, 1);
    }

    /**
     * Creates an equilateral triangle.
     *
     * @param side the length of all three sides
     */
    public Triangle(int side) {
        this(side, side, side);
    }

    /**
     * Creates a triangle with three side lengths.
     *
     * @param sideA first side
     * @param sideB second side
     * @param sideC third side
     */
    public Triangle(int sideA, int sideB, int sideC) {
        this.sideA = Math.abs(sideA);
        this.sideB = Math.abs(sideB);
        this.sideC = Math.abs(sideC);
    }

    public int getSideA() {
        return sideA;
    }

    public int getSideB() {
        return sideB;
    }

    public int getSideC() {
        return sideC;
    }

    /**
     * Sets all three side lengths.
     */
    public void setSides(int sideA, int sideB, int sideC) {
        this.sideA = Math.abs(sideA);
        this.sideB = Math.abs(sideB);
        this.sideC = Math.abs(sideC);
    }

    /**
     * Sets the first two sides to the same length
     * and the third side to another length.
     */
    public void setSides(int length, int other) {
        this.sideA = Math.abs(length);
        this.sideB = Math.abs(length);
        this.sideC = Math.abs(other);
    }

    /**
     * Sets all three sides to the same length.
     */
    public void setSides(int length) {
        int absoluteLength = Math.abs(length);

        this.sideA = absoluteLength;
        this.sideB = absoluteLength;
        this.sideC = absoluteLength;
    }

    /**
     * Checks whether all three sides are equal.
     */
    public boolean isEquilateral() {
        return sideA == sideB && sideB == sideC;
    }

    /**
     * Checks whether exactly two sides are equal.
     */
    public boolean isIsosceles() {
        return (sideA == sideB && sideA != sideC)
                || (sideA == sideC && sideA != sideB)
                || (sideB == sideC && sideB != sideA);
    }

    /**
     * Checks whether all three sides are different.
     */
    public boolean isScalene() {
        return sideA != sideB
                && sideA != sideC
                && sideB != sideC;
    }

    /**
     * Calculates the perimeter of the triangle.
     *
     * @return sum of all three sides
     */
    public int getPerimeter() {
        return sideA + sideB + sideC;
    }

    /**
     * Calculates the average side length.
     *
     * @return average length of the three sides
     */
    public int getAverageLength() {
        return (sideA + sideB + sideC) / 3;
    }

    /**
     * Creates an independent copy of this triangle.
     *
     * @return a new Triangle with the same side lengths
     */
    public Triangle copy() {
        return new Triangle(sideA, sideB, sideC);
    }
}
