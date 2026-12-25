package Oops.com.inheritance;

import java.util.Scanner;

public class PersonalLoan extends Loanimpl {

	void getpersonalLoanDocInfo() {
		System.out.println("All the personal loan doucumnets verified successfully");
	}

	public static void main(String[] args) {

		System.out.println("main method started ");
		System.out.println(" welcome to guru personal loan banking");

		PersonalLoan pl = new PersonalLoan();
		double salary = pl.getcustomersalary();
		int age = pl.getcustomerage();
		int cibil = pl.getcibilescore();
		pl.getpersonalLoanDocInfo();

		if (salary >= 900000.00 && age >= 26 && (cibil >= 300 && cibil <= 900)) {

			System.out.println(" Basic information  is validated check personal datails:");
			if (pl.isphonevalid() && pl.isaadharvalid() && pl.ispanvalid()) {
				System.out.println("Details are goood loan got approved");
				System.out.println("your loan ROI is:" + pl.getloanROI());

			} else {
				System.out.println(" something is went wrong!");
			}
		} else {
			System.out.println("you are not eligible for personal loan and got rejected");
		}

		System.out.println("main method ended");

	}

}
