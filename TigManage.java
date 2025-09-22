package akongPacker;
import java.util.*;
public class TigManage {
public Stack<Container> Scontainer = new Stack<>();
public Queue<Ship> Qship = new LinkedList<>();


public void tigManageSaContainer(Container object){
		Scontainer.push(object);
		System.out.println("Stored Successfully!");
	
	}

public void tigViewSaWareHouse() {
	System.out.println("TOP->");
	for(Container object: Scontainer) System.out.println(object);
	System.out.println("<-BOTTOM");
}

public void tigRegisterUgTruck(Ship object) {
	Qship.add(object);
	System.out.println("Truck Registered Successfully!");
}

public void tigViewSatrucks() {
	System.out.println("TOP->");
	for(Ship object: Qship) System.out.println(object);
	System.out.println("<-BOTTOM");
}

public void EloadNaSaTruck() {
	Container load = Scontainer.pop();
	Ship truck = Qship.remove();
	System.out.println(load + "->" + truck + "Successfully!");
}

}
