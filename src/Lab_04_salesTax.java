//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Lab_04_salesTax{
    public static void main (String[] args){
       double purchacePrice = 50.00;
        double salesTax = .005;
        double totalCost =0.00;
        double overAllTotalCost =0.00;
     totalCost = purchacePrice * salesTax;
     overAllTotalCost = totalCost + purchacePrice;
     System.out.println(" Yor sales purcahse price is" + purchacePrice + "and your total cost including taxes is" + overAllTotalCost);
}
}

