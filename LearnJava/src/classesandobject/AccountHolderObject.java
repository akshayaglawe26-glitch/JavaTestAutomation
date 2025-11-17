package classesandobject;

public class AccountHolderObject {
	public static void main(String[] args) {
		AccountHolder tom = new AccountHolder();
		AccountHolder henry = new AccountHolder();
		AccountHolder sarah = new AccountHolder();
		
		tom.firstName ="Tom";
		tom.lastName = "Smith";
		tom.age = 21;
		tom.accountBalance = 10000;
		
		tom.testEligibleForCreditCard();
		System.out.println("Is Tom Eligible fot Crdeit Card: " + tom.eligibleForCreditCard);
		
		henry.firstName ="Henry";
		henry.lastName = "Hill";
		henry.age = 31;
		henry.accountBalance = 20000;
		
		henry.testEligibleForCreditCard();
		System.out.println("Is Henry Eligible fot Crdeit Card: " + henry.eligibleForCreditCard);
		
		sarah.firstName ="Sarah";
		sarah.lastName = "Miller";
	    sarah.age = 41;
		sarah.accountBalance = 30000;
		
		sarah.testEligibleForCreditCard();
		System.out.println("Is Sarah Eligible fot Crdeit Card: " + sarah.eligibleForCreditCard);
	}
	
	

}
