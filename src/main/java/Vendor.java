/*
   Author: Cary
   This class implements a vendor that sells one kind of items.
   A vendor carries out sales transactions.
*/

public class Vendor {
    // Fields:
    private int price;
    private int stockCount;
    private int depositCent;
    private int change;
    private static double totalSales = 0.0f;

    //  Constructor
    //  Parameters:
    //    int price of a single item in cents
    //    int number of items to place in stock
    public Vendor(int price, int stockCount) {
        this.price = price;
        this.stockCount = stockCount;
    }

    public static double getTotalSales() {
        return totalSales;
    }

    //  Sets the quantity of items in stock.
    //  Parameters:
    //    int number of items to place in stock
    //  Return:
    //    None
    public void setStock(int num) {
        stockCount = num;
    }

    //  Returns the number of items currently in stock.
    //  Parameters:
    //    None
    //  Return:
    //    int number of items currently in stock
    public int getStock() {
        return stockCount;
    }

    //  Adds a specified amount (in cents) to the deposited amount.
    //  Parameters:
    //    int number of cents to add to the deposit
    //  Return:
    //    None
    public void addMoney(int cents) {
        depositCent += cents;
    }

    //  Returns the currently deposited amount (in cents).
    //  Parameters:
    //    None
    //  Return:
    //    int number of cents in the current deposit
    public int getDeposit() {
        return depositCent;
    }

    //  Implements a sale.  If there are items in stock and
    //  the deposited amount is greater than or equal to
    //  the single item price, then adjusts the stock
    //  and calculates and sets change and returns true;
    //  otherwise refunds the whole deposit (moves it into change)
    //  and returns false.
    //  Parameters:
    //    None
    //  Return:
    //    boolean successful sale (true) or failure (false)
    public boolean makeSale() {
        boolean sold = false;
        if (stockCount > 0 && depositCent >= price) {
            stockCount--;  // Sold
            // Calculate the change
            change = depositCent - price;
            // Convert cents to dollar, and add to total sales
            totalSales += price / 100.0;  // 1 cent = 1/100 dollar
            sold = true;
        } else {
            change = depositCent;  // Refund
        }
        // Take money back
        depositCent = 0;
        return sold;
    }

    //  Returns and zeroes out the amount of change (from the last
    //  sale or refund).
    //  Parameters:
    //    None
    //  Return:
    //    int number of cents in the current change
    public int getChange() {
        return change;
    }
}
