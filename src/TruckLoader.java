import java.util.Scanner;
public class TruckLoader {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Number of boxes that can fit in the truck: ");
		int totalBox = input.nextInt(); 
		
		String[] customerArray = new String[totalBox];
		double[] weightArray = new double[totalBox];
		boolean[] dangerousArray = new boolean[totalBox];
		
		for (int i = 0; i<totalBox ; i++) {
			
			System.out.print("\nEnter the customer name for box " + (i+1) + ": ");
			customerArray[i] = input.next().toLowerCase();
			
			System.out.print("Enter the weight of box " + (i+1) + ": ");
			weightArray[i] = input.nextDouble();
			
			System.out.print("Enter (y) or (n) if box " + (i+1) + " contains dangerous goods: ");
			String tof = input.next().toLowerCase();
			if(tof.equals("y"))
				dangerousArray[i] = true;
			else
				dangerousArray[i] = false;
		}
		
		System.out.println("Thank you, all info regarding boxes has been entered\n");
		
		System.out.print("Would you like to :"
				+ "\n	(a)List all the entries in the database"
				+ "\n	(b)Search box by customer name"
				+ "\n	(c)List boxes by dangerous good"
				+ "\n	(d)quit");
		String menu = input.next().toLowerCase();
		while(true) {
			
			if(menu.equals("a")) {
				
				for (int i = 0;i<totalBox ; i++) {
					System.out.println("\nBox " + (i+1) 
							+ "\nCustomer Name  : " + customerArray[i]
							+ "\nBox Weight (kg): " + weightArray[i] 
							+ "\nDangerous goods: " + dangerousArray[i] + "\n");
				}
			}
			
			else if(menu.equals("b")) {
				System.out.print("Enter Customer Name: ");
				String customerName = input.next().toLowerCase();
				
				for (int i =0; i<customerArray.length ; i++) {
					
					if (customerArray[i].equals(customerName))
						System.out.println("\nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerArray[i]
								+ "\nBox Weight (kg): " + weightArray[i] 
								+ "\nDangerous goods: " + dangerousArray[i] + "\n");
				}
					
			}
			
			else if(menu.equals("c")) {
				System.out.print("Enter (d) for dangerous boxes search or (s) for non Dangerous boxes search");
				String hazardSearch = input.next().toLowerCase();
				
				for (int i =0; i<dangerousArray.length ; i++) {
					
					if (dangerousArray[i]== true || hazardSearch.equals("d")) {
						System.out.println("/nBox " + (i+1) 
								+ "\nCustomer Name  : " + customerArray[i]
								+ "\nBox Weight (kg): " + weightArray[i] 
								+ "\nDangerous goods: " + dangerousArray[i] + "\n");
					}	
					else if (dangerousArray[i]== false || hazardSearch.equals("s")) {
						System.out.println("Box " + (i+1) 
								+ "\nCustomer Name  : " + customerArray[i]
								+ "\nBox Weight (kg): " + weightArray[i] 
								+ "\nDangerous goods: " + dangerousArray[i] + "\n");
					}
				}	
			}
			else if(menu.equals("d"))
				break;
			
			else
				System.out.println("Unknow option, please try again.");
		}
	}
}
