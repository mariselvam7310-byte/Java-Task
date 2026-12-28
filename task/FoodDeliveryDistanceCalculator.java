import java.util.Scanner;

public class FoodDeliveryDistanceCalculator {

    static int calculateDeliveryCharge(int distance) {
        int charge;

        if (distance <= 3) {
            charge = distance * 20;
        } else if (distance <= 7) {
            charge = 3 * 20 + (distance - 3) * 15;
        } else {
            charge = 3 * 20 + 4 * 15
                    + (distance - 7) * 10;
        }

        return charge;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int distance = sc.nextInt();

        System.out.println("Delivery Charge: "
                + calculateDeliveryCharge(distance));

        sc.close();
    }

}
