package Day02_JavaProgrammingelements;

public class problem6 {
    public static void main(String[] args) {
        double fee = 125000;
        double discountpercent = 10;
        double discount = (fee * discountpercent) / 100;
        double finalfee = fee - discount;

        System.out.println("the discount amount is inr " + discount + " and final discounted fee is inr " + finalfee);
    }

}
