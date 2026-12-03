package chapter5;

import java.util.Scanner;

abstract class Account{
	protected String id;
	protected double balance;
	protected double rate;
	
	public Account() {
		
	}
	
	public Account(String id, double balance, double rate) {
		this.id = id;
        this.balance = balance;
        this.rate = rate;
	}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }
    
    public abstract double getInterest();
	
    protected String rateText() {
        return String.format("%.2f%%", rate * 100);
    }
}

class TimeAccount extends Account{
    private int months;
    
    public TimeAccount() {
		super();
	}
    
    public TimeAccount(String id, double balance, int months, double rate) {
        super(id, balance, rate);
        this.months = months;
    }
    
    public int getMonths() {
        return months;
    }

    public void setMonths(int months) {
        this.months = months;
    }
    
    @Override
    public double getInterest() {
    	return balance*(rate/12)*months;
    }
    
    @Override
    public String toString() {
    	return String.format("account:%s balance:%.2f months:%d interest:%.2f (rate:%s)",id, balance, months, getInterest(), rateText());
    }
}

class MoneyAccount extends Account{
    private int days;
    
    public MoneyAccount() {
        super();
    }
    
    public MoneyAccount(String id, double balance, int days, double rate) {
        super(id, balance, rate);
        this.days = days;
    }
    
    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }
    
    @Override
    public double getInterest() {
        return balance * rate / 365 * days;
    }
    
    @Override
    public String toString() {
    	return String.format("account:%s balance:%.2f days:%d interest:%.2f (rate:%s)",id, balance, days, getInterest(), rateText());
    }
}
public class Test3BkAt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        // ---- 定期存款账户 ----
        System.out.print("ID:");
        String id1 = sc.next();
        System.out.print("Balance:");
        double b1 = sc.nextDouble();
        System.out.print("Months:");
        int months = sc.nextInt();
        System.out.print("Rate:");
        double r1 = sc.nextDouble();

        Account t = new TimeAccount(id1, b1, months, r1);
        System.out.println(t);
        // ---- 理财账户 ----
        System.out.print("ID:");
        String id2 = sc.next();
        System.out.print("Balance:");
        double b2 = sc.nextDouble();
        System.out.print("Days:");
        int days = sc.nextInt();
        System.out.print("Rate:");
        double r2 = sc.nextDouble();

        Account m = new MoneyAccount(id2, b2, days, r2);
        System.out.println(m);
	}

}


//Scanner sc = new Scanner(System.in);
//// ---- 定期存款账户 ----
//System.out.print("ID:");
//System.out.print("Balance:");
//System.out.print("Months:");
//System.out.print("Rate:");
//String id1 = sc.next();
//double b1 = sc.nextDouble();
//int months = sc.nextInt();
//double r1 = sc.nextDouble();
//
//Account t = new TimeAccount(id1, b1, months, r1);
//System.out.println(t);
//// ---- 理财账户 ----
//System.out.print("ID:");
//System.out.print("Balance:");
//System.out.print("Days:");
//System.out.print("Rate:");
//String id2 = sc.next();
//double b2 = sc.nextDouble();
//int days = sc.nextInt();
//double r2 = sc.nextDouble();
//
//Account m = new MoneyAccount(id2, b2, days, r2);
//System.out.println(m);