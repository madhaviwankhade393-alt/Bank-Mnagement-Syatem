package com.BankServices;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class BankServiceImpl implements BankServices{
String uname;
int password;
static double balance;
// balance la static banvla  kanarn object create zalyavr pratyek veles balance chi new copy create hot hoti ani balance null show krt hota


List l1=new ArrayList();



@Override
   public List checkBalance() {
	System.out.println("Balance: "+balance +" ru");
	
	return null; 
}

@Override
public void withdrawl() {
	System.out.println("Enter Amount for withdrawl");
	Scanner sc=new Scanner(System.in);
	double balance1=sc.nextDouble();
	if(balance!=0 && balance1 < balance ) {
	this.balance-=balance1; 	
	System.out.println("Amount Debited Successfully");
	}
	else{
	System.out.println("Insufficient Balance..!");
	}
}

@Override
public List deposite() {
	System.out.println("Enter Amount for Deposit");
	Scanner sc=new Scanner(System.in);
	double balance1=sc.nextDouble();
	this.balance+=balance1; 
	System.out.println("Amount credited Successfully");
	l1.add(balance1); 
	return l1; 
} 
public BankServiceImpl() {
	super();	
}

@Override
public void transHistory() {
	 
}
}
