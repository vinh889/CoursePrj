package edu.iuh.it.cs;

import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập chiều dài: ");
        double length = sc.nextDouble();

        System.out.print("Nhập chiều rộng: ");
        double width = sc.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("Chu vi: " + rect.getPerimeter());
        System.out.println("Diện tích: " + rect.getArea());
        System.out.println("Thông tin: " + rect.toString());

        sc.close();
    }
}
