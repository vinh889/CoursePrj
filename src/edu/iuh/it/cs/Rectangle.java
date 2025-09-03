/**
 * @description: This class represents a Rectangle with length and width
 * @author: Thái Nguyễn Tuấn Vinh
 * @version: 21,0
 * @created: 3/09/2025 9h30
 */

package edu.iuh.it.cs;

public class Rectangle {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("Length and width must be greater than 0");
        }
        this.length = length;
        this.width = width;
    }

    // Getter & Setter
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length < 0) {
            throw new IllegalArgumentException("Length must be greater than 0");
        }
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width < 0) {
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        this.width = width;
    }

    // Method tính chu vi
    public double getPerimeter() {
        return 2 * (length + width);
    }

    // Method tính diện tích
    public double getArea() {
        return length * width;
    }

    // Method biểu diễn dưới dạng chuỗi
    @Override
    public String toString() {
        return "Rectangle[length=" + length + ", width=" + width +
               ", area=" + getArea() + ", perimeter=" + getPerimeter() + "]";
    }
}