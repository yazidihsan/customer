package payment;

import model.Customer;

public abstract class Payment {
    private double amount;
    private boolean paid = false;
  public Payment(double amount){
      this.amount = amount;
  }

  public double getAmount(){
      return amount;
  }

  public boolean isPaid(){
      return !paid;
  }

  public void setIsPaid(boolean paid){
      this.paid = paid;
  }

  public abstract boolean pay( Customer customer );

}
