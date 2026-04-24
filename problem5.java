abstract class Loan{
    double LoanAmount=100000;
    abstract void calculateInterest();
}

class HomeLoan extends Loan{
    void calculateInterest(){
        double interest=LoanAmount*0.08;
        System.out.println("Home Loan Interested: "+interest+ "BDT");
    }
}

class CarLoan extends Loan{
    void calculateInterest(){
    double interest=LoanAmount*0.1;
        System.out.println("CarLoan Interested: "+ interest+ "BDT");
    }
}

class EducationLoan extends Loan{
    void calculateInterest(){
     double interest=LoanAmount*0.06;
        System.out.println("Education Interested: "+interest+ "BDT");
    }
}

public class problem5 {
    public static void main(String[] args) {
    Loan l1=new HomeLoan();
    Loan l2= new CarLoan();
    Loan l3=new EducationLoan();

        System.out.println("\n------Calculated Loan------");


    l1.calculateInterest();
    l2.calculateInterest();
    l3.calculateInterest();
    }
}
