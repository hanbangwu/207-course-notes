/**
 * Contains the class Rectangle.
 */
public class Rectangle {

  private double width;
  private double height;

  /**
   * Constructs a Rectangle instance.
   *
   * @param w is the width
   * @param h is the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of the Rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by a factor.
   *
   * @param factor is the coefficient
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether self is larger than the other rectangle.
   *
   * @param other is the other rectangle
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
