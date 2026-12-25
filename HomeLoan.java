package Oops.com.inheritance;

public class HomeLoan extends Loanimpl {

	@Override
	public double getloanROI() {
		double roi = 6.7;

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
	public static void main(String[] args) {

		HomeLoan hl = new HomeLoan();

		System.out.println("main method started ");
		System.out.println(" welcome to guru Home loan banking");

		double salary = hl.getcustomersalary();
		int age = hl.getcustomerage();
		int cibil = hl.getcibilescore();

		if (salary >= 800000.00 && age >= 25 && (cibil >= 300 && cibil <= 900)) {

			System.out.println(" Basic information  is validated check personal datails:");
			if (hl.isphonevalid() && hl.isaadharvalid() && hl.ispanvalid()) {
				System.out.println("Details are goood loan got approved");
				System.out.println("your loan ROI is:" + hl.getloanROI());

			} else {
				System.err.println(" something is went wrong!");
			}
		} else {
			System.err.println("you are not eligible for Home loan and got rejected");

		}
		hl.getHomeLoanDocInfo();
	}

	private void getHomeLoanDocInfo() {
		System.out.println("All the personal loan doucumnets verified successfully");

	}
}
