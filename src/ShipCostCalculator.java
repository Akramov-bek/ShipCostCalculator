import java.util.Scanner;

public class ShipCostCalculator

{ public static void main(String[] args)
	{
		double itemPrice = 0.0;
        final double SHIP_RATE = 0.02; // 2% of the item price
        final double FREE_SHIP_THRESHOLD = 100; // Free shipping for orders $100 or more
        double shipCost = 0.0;
        double totalCost = 0.0;
        String trash = "";

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the item price: ");
        if(input.hasNextDouble()) {
            itemPrice = input.nextDouble();
            input.nextLine(); // Clear newline from the buffer

            if (itemPrice >= FREE_SHIP_THRESHOLD)
            {
                shipCost = 0;
                totalCost = itemPrice;
            } else
            {
                shipCost = (itemPrice - totalCost) * SHIP_RATE;
                totalCost = itemPrice + shipCost;
                }
                System.out.printf("Item price: $%.2f\n", itemPrice);
                System.out.printf("Shipping Cost: $%.2f\n", shipCost);
                System.out.printf("Total cost: $%.2f\n", totalCost);


        }
        else
        {
            trash = input.nextLine();
            System.out.println("Invalid item price input: " + trash);
            System.out.println("Exiting... Run the program again and enter a valid item price");
            System.exit(0);
        }

        }

	}

