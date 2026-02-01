package atm;

public class Atm {
	private double balance;
	private double depositamount;
	private double withdrawamount;
	public Atm() {
		super();
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double getDepositamount() {
		return depositamount;
	}
	public void setDepositamount(double depositamount) {
		this.depositamount = depositamount;
	}
	public double getWithdrawamount() {
		return withdrawamount;
	}
	public void setWithdrawamount(double withdrawamount) {
		this.withdrawamount = withdrawamount;
	}
	@Override
	public String toString() {
		return "Atm [balance=" + balance + ", depositamount=" + depositamount + ", withdrawamount=" + withdrawamount
				+ "]";
	}
	

}
