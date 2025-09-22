package Day02_JavaProgrammingelements;

public class problem04 {
	public static void main(String[] args) {
        int costPrice = 129;
        int sellingPrice = 191;
        int profit = sellingPrice - costPrice;
        double profitPercent = (profit * 100.0) / costPrice;

        System.out.println("The Cost price is INR " + costPrice + " and Selling price is INR " + sellingPrice +
                "\nThe Profit is INR " + profit + " and the profit percentage is " + profitPercent);
    }
}
