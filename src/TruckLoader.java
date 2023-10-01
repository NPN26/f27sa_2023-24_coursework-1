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
			
			System.out.print("Enter the customer name for box " + (i+1) + " : ");
			customerArray[i] = input.next();
			
			System.out.print("Enter the weight of box " + (i+1) + " : ");
			weightArray[i] = input.nextDouble();
			
			System.out.print("Enter (y) or (n) if box " + (i+1) + " contains dangerous goods: ");
			String tof = input.next().toLowerCase();
			if(tof.equals("y"))
				dangerousArray[i] = true;
			else
				dangerousArray[i] = false;
		}
		
		System.out.println("Thank you, all info regarding boxes has been entered");
		
		
	}

}
