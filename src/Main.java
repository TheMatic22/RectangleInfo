import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double width = 0;
        double height = 0;
        boolean valid = false;

        do {
            System.out.println("Please enter the width of the rectangle: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                in.nextLine();
                if(width > 0){
                    valid = true;
                }else{
                    System.out.println("Width must be greater than zero.");
                }
            }else{
                System.out.println("Invalid Input. Please enter a number. ");
                in.nextLine();
                valid = false;
            }
        }while (!valid);

        do {
            System.out.println("Please enter the height of the rectangle: ");
            if (in.hasNextDouble()) {
                height = in.nextDouble();
                in.nextLine();
                valid = height > 0;
                if(height>0){
                    valid = true;
                }else{
                    System.out.println("Height must be greater than zero.");
                }
            }else{
                System.out.println("Invalid Input. Please enter a number. ");
                in.nextLine();
                valid = false;
            }
        }while (!valid);

        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.printf("Area: %.2f\n " , area);
        System.out.printf("Perimeter: %.2f\n " , perimeter);
        System.out.printf("Diagonal: %.2f\n ", diagonal);

        in.close();
    }
}