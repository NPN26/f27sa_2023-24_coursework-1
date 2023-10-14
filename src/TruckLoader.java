import java.util.Scanner;
public class TruckLoader {
	public static void main(String[] args) {
		//introduction
		System.out.println(" 				   ----------------------------------");
		System.out.println("				  | WELCOME TO THE TRUCK LOADER DATA |");
		System.out.println("				   ----------------------------------"+ "\n");
		System.out.println("The calculator that will help you input box data and request data about boxes under specific conditions");
		System.out.println("=======================================================================================================\n");
		//Input Scanner
		Scanner input = new Scanner(System.in);
		System.out.print("Number of boxes that can fit in the truck: ");
		int totalBox = input.nextInt(); 
		//Array for storing data
		String[] customerNames = new String[totalBox];			//array to store customer array
		double[] weightBoxes = new double[totalBox];			//array to store the weight of the boxes
		boolean[] dangerousArray = new boolean[totalBox];		//array to store if the box has dangerous goods or safe
		//Loop for box info
		for (int i = 0; i<totalBox ; i++) {
			//customer name input
			System.out.print("\nEnter the customer name for box " + (i+1) + ": ");
			customerNames[i] = input.next().toLowerCase();
			//weight input
			System.out.print("Enter the weight of box " + (i+1) + ": ");
			weightBoxes[i] = input.nextDouble();
			//dangerous good input
			System.out.print("Enter (y) or (n) if box " + (i+1) + " contains dangerous goods: ");
			String tof = input.next().toLowerCase();
			if(tof.equals("y"))
				dangerousArray[i] = true;
			else
				dangerousArray[i] = false;
		}
		System.out.println("Thank you, all info regarding boxes has been entered\n");
		while(true) {
			//menu for user to request data
			System.out.print("Would you like to :"
					+ "\n	(a)List all the entries in the database"
					+ "\n	(b)Search box by customer name"
					+ "\n	(c)List boxes by dangerous good"
					+ "\n	(q)quit\n");
			//Input for menu
			String menu = input.next().toLowerCase();
			//Option 1 - list all data
			if(menu.equals("a")) {
				for (int i = 0 ; i<totalBox ; i++) {
					System.out.println("\nBox " + (i+1) 
							+ "\nCustomer Name  : " + customerNames[i]
							+ "\nBox Weight (kg): " + weightBoxes[i] 
							+ "\nDangerous goods: " + dangerousArray[i] + "\n");
				}
			}
			//Option 2 - Data according to customer name
			else if(menu.equals("b")) {
				//customer name input
				System.out.print("Enter Customer Name: ");
				String customerName = input.next().toLowerCase();
				//outputs the data for specific condition
				for (int i =0 ; i<customerNames.length ; i++) {
					if (customerNames[i].equals(customerName))
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerNames[i]
								+ "\nBox Weight (kg): " + weightBoxes[i] 
								+ "\nDangerous goods: " + dangerousArray[i] + "\n");
				}	
			}
			//Option 3 - Data according to dangerous goods
			else if(menu.equals("c")) {
				//dangerous goods input
				System.out.print("Enter (danger) for dangerous boxes search or (safe) for non Dangerous boxes search ");
				String hazardSearch = input.next().toLowerCase();
				//Output loop
				for (int i =0 ; i<dangerousArray.length ; i++) {
					//Data for dangerous goods
					if (dangerousArray[i]== true && hazardSearch.equals("danger")) {
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerNames[i]
								+ "\nBox Weight (kg): " + weightBoxes[i] 
								+ "\nDangerous goods: " + dangerousArray[i] + "\n");
					}	
					//Data for non-dangerous goods
					else if (dangerousArray[i]== false && hazardSearch.equals("safe")) {
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerNames[i]
								+ "\nBox Weight (kg): " + weightBoxes[i] 
								+ "\nDangerous goods: " + dangerousArray[i] + "\n");
					}
				}	
			}
			//Option 4 - Exit
			else if(menu.equals("q")) {
				System.out.println("Thank You for using Truck Loader");
				break;
			}
			//For unknown answer
			else
				System.out.println("Unknow option, please try again.");
		}
	}
}