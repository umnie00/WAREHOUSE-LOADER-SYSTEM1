package akongPacker;

public class Container {
String id;
String desc;
double quantity;

public Container(String id, String desc, double quantity){
	this.id = id;
	this.desc=desc;
	this.quantity=quantity;
}

public String toString() {
	return id +"|"+ desc +"|"+ quantity; 
}
	
}
