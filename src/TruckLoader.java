import java.util.Scanner;
public class TruckLoader {
	public static void main(String[] args) {
		// 	Introduction
		System.out.println(" 				   ----------------------------------");
		System.out.println("				  | WELCOME TO THE TRUCK LOADER DATA |");
		System.out.println("				   ----------------------------------"+ "\n");
		System.out.println("The calculator that will help you input box data and request data about boxes under specific conditions");
		System.out.println("=======================================================================================================\n");
		
		// Scanner Input
		Scanner input = new Scanner(System.in);
		System.out.print("Number of boxes that can fit in the truck: ");
		int totalBox = input.nextInt(); 
		
		// Data Arrays
		String[] customerNames = new String[totalBox];			// array to store customer array
		double[] weightBoxes = new double[totalBox];			// array to store the weight of the boxes
		boolean[] dangerousArray = new boolean[totalBox];		// array to store if the box has dangerous goods or safe
		
		// Storing user Input in Arrays
		for (int i = 0; i<totalBox ; i++) {
			// Customer name input
			System.out.print("\nEnter the customer name for box " + (i+1) + ": ");
			customerNames[i] = input.next().toLowerCase();
			// Weight input
			System.out.print("Enter the weight of box (kg) " + (i+1) + ": ");
			weightBoxes[i] = input.nextDouble();
			// Dangerous good input
			System.out.print("Enter (y) or (n) if box " + (i+1) + " contains dangerous goods: ");
			String tof = input.next().toLowerCase();
			if(tof.equals("y")) {
				dangerousArray[i] = true;
			}
			else if(tof.equals("n")) {
				dangerousArray[i] = false;
			}
		}
		System.out.println("Thank you, all info regarding boxes has been entered\n");
		
		// Menu driven program
		while(true) {
			// Menu
			System.out.print("Would you like to :"
					+ "\n	(a)List all the entries in the database"
					+ "\n	(b)Search box by customer name"
					+ "\n	(c)List boxes by dangerous good"
					+ "\n	(q)quit\n");
			
			// Input
			String menu = input.next().toLowerCase();
			
			// Option 1 - list all data
			if(menu.equals("a")) {
				for (int i = 0 ; i<totalBox ; i++) {
					String goodsType = dangerousArray[i] ? "Dangerous" : "Safe";
					System.out.println("\nBox " + (i+1) 
							+ "\nCustomer Name  : " + customerNames[i]
							+ "\nBox Weight (kg): " + weightBoxes[i] 
							+ "\nBox Type: " + goodsType + "\n");
				}
			}
			// Option 2 - Data according to customer name
			else if(menu.equals("b")) {
				// Customer name User input
				System.out.print("Enter Customer Name: ");
				String customerName = input.next().toLowerCase();
				// Output loop
				for (int i =0 ; i<customerNames.length ; i++) {
					if (customerNames[i].equals(customerName)) {
						String goodsType = dangerousArray[i] ? "Dangerous" : "Safe";
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerNames[i]
								+ "\nBox Weight (kg): " + weightBoxes[i] 
								+ "\nBox Type: " + goodsType + "\n");
					}
				}	
			}
			// Option 3 - Data according to dangerous goods
			else if(menu.equals("c")) {
				// Dangerous goods User input
				System.out.print("Enter (d) for dangerous boxes search or \n (s) for non Dangerous boxes search ");
				String hazardSearch = input.next().toLowerCase();
				// Output loop
				for (int i =0 ; i<dangerousArray.length ; i++) {
					// Data for dangerous goods
					if (dangerousArray[i]== true && hazardSearch.equals("d")) {
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerNames[i]
								+ "\nBox Weight (kg): " + weightBoxes[i] 
								+ "\nBox Type: " + "Dangerous" + "\n");
					}	
					// Data for non-dangerous goods
					else if (dangerousArray[i]== false && hazardSearch.equals("s")) {
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerNames[i]
								+ "\nBox Weight (kg): " + weightBoxes[i] 
								+ "\nBox Type: " + "Safe" + "\n");
					}
				}	
			}
			// Option 4 - Exit
			else if(menu.equals("q")) {
				System.out.println("Thank You for using Truck Loader");
				break;
			}
			// Unknown input
			else
				System.out.println("Unknow option, please try again.");
		}
	}
}