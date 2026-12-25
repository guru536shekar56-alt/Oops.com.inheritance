package Oops.com.inheritance;

import java.util.Scanner;

public class Loanimpl implements Loan {

	static Scanner sc = new Scanner(System.in);

	@Override
	public boolean isphonevalid() {

		System.out.println("enter your phone number:");
		String phone = sc.next();
		return phone.matches("[6-9]{1}[0-9]{9}");

	}

	@Override
	 public boolean isaadharvalid() {
		System.out.println("enter aadhar number:");
		String aadhar = sc.next();
		return aadhar.matches("[1-9]{1}[0-9]{11}");

	}

	@Override
	public boolean ispanvalid() {
		System.out.println("enter a PAN number:");
		String pan = sc.next();
		return pan.matches("[a-z]{5}[0-9]{4}[a-z]{1}");

	}

	@Override
	public double getloanROI() {
		double roi = 8.7;

		int cibil = getcibilescore();

		if (cibil >= 300 && cibil <= 549) {
			System.out.println(
					"Fair or poor Signals higher risk due to past defaults, missed EMI payments, or high credit dependence, which can lead to loan rejections or higher interest rates.");
			roi = roi + 5.0;

		} else if (cibil >= 550 && cibil <= 699)

		{

			System.out.println(
					"Good / Average: A decent score, though lenders may look more closely at your recent payment history.");
			roi = roi + 2.0;

		} else if (cibil >= 700 && cibil <= 749) {
			System.out.println("good low risk better chances to approval loan");
			roi = roi + 1.5;

		} else if (cibil >= 750 && cibil <= 900) {
			System.out.println(
					" Excellent / Good: Indicates high creditworthiness. Lenders view you as low-risk, making it easier to get quick loan approvals and lower interest rates.");
			roi = roi + 0.5;

		} else {
			System.out.println(" Invali cibil informtion !! can you connet with relationship manager of your banking");

			roi = roi + 10.0;

		}
		return roi;
	}

	@Override
	public int getcibilescore() {
		System.out.println("enter your cibil score:");
		int cibil = sc.nextInt();
		return cibil;

	}

	@Override
	public double getcustomersalary() {
		System.out.println("enter your salary:");
		double salary = sc.nextDouble();
		return salary;

	}

	@Override
	public int getcustomerage() {
		System.out.println("enter your age:");
		int age = sc.nextInt();
		return age;

	}

}
