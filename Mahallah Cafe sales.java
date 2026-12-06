public class Broken {
  public static void main(String[] args) {
    final double PI = 3.14159;
    int radius = 5;
    double area = radius * radius * pi;
    int totalMarks = 7;
    int count = 2;
    double average = totalMarks / count;
    int rounded = average;
    System.out.println("Area: " + area)
    System.out.println("Average: " + average);
    System.out.println("Rounded down: " + rounded);
  }
}
