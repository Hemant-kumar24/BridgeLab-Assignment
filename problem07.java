package Day02_JavaProgrammingelements;

public class problem07 {
	public static void main(String[] args) {
        double radiuskm = 6378;
        double volumekm3 = (4.0 / 3.0) * Math.PI * Math.pow(radiuskm, 3);
        double radiusmiles = radiuskm / 1.6;
        double volumemiles3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusmiles, 3);

        System.out.println("the volume of earth in cubic kilometers is " + volumekm3 +
                " and cubic miles is " + volumemiles3);
    }
}
