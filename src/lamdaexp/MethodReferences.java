package lamdaexp;
 interface PaymentServices{
	 void makePayment();
 }
 class Debitcard{
	 void makePaymentUsingDebit() {
		 System.out.println("Making Using Debit Card");
	 }
 }
public class MethodReferences {
	public static void main(String[] args) {
		Debitcard dc=new Debitcard();
		PaymentServices ps1=()->
		 System.out.println("Making payment Using credit Card");
		 
		 PaymentServices ps=dc::makePaymentUsingDebit;
		 ps.makePayment();
		 ps1.makePayment();
		 
	}

}
 