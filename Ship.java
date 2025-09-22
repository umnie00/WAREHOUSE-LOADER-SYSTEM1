package akongPacker;

public class Ship {
String shipName;
String Dname;

public Ship(String shipName, String dname) {
	this.shipName=shipName;
	this.Dname=dname;
}

public String toString() {
	return shipName + "|" + Dname;
}
}
