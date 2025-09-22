package akongPacker;

import java.util.*;

public class maain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TigManage manager = new TigManage();



		int ch;
		do{
		System.out.println("=====WELCOME TO WAREHOUSE LOADING SYSTEM=====");
		chooseHere();
		 ch = sc.nextInt();
		sc.nextLine();

			switch(ch) {
			case 1:
				System.out.println("Enter Id:");
				String id = sc.next();

				System.out.println("Enter Name: ");
				String desc = sc.next();

				System.out.println("Enter Quantity: ");
				double quantity = sc.nextInt();

				manager.tigManageSaContainer(new Container(id, desc, quantity));
				break;

			case 2:
				manager.tigViewSaWareHouse();
				break;

			case 3:
				System.out.println("Enter Plate: ");
				String plate = sc.next();
				System.out.println("Enter Drivers Name:");
				String dName = sc.nextLine();
				manager.tigRegisterUgTruck(new Ship(plate, dName));
				break;
			case 4:
				manager.tigViewSatrucks();
				break;
			case 5:
				manager.EloadNaSaTruck();
				break;
			case 6:
				break;
			default:
				System.out.println("Invalid input");
			}
			
		}while(ch!=6);
sc.close();
	}

	public static void chooseHere() {
		System.out.println(
				"=== Warehouse Loading System ===\n" + "[1] Store item (push)\n" + "[2] View warehouse stack\r\n"
						+ "[3] Register arriving truck (enqueue)\n" + "[4] View waiting trucks\r\n"
						+ "[5] Load next truck (pop item + poll truck)\n" + "[0] Exit\n" + "Choose: ");
	}
}
