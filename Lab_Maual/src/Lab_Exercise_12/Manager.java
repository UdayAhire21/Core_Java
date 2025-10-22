package Lab_Exercise_12;

public class Manager extends Employee {
	
	double pa;
	double fa;
	double oa;
	
	public Manager(int id, String name, int salary, Date doj, double pa,double fa,double oa) {
		super(id, name, salary, doj);
			this.pa = pa;
			this.fa = fa;
			this.oa = oa;
	}
	
	public void Calculatesalary() {
		super.salary += (0.8)*pa;
		super.salary += (1.3)*fa;
		super.salary += (0.3)*oa;
		
	}
	
	public void DisplayDetails() {
		super.PrintDisplay();
		System.out.println("The Petrol Allowance is: "+pa);
		System.out.println("The Food Allowance is: "+fa);
		System.out.println("The Other Allowance is: "+oa);
		System.out.println("The total salary in hand of manager is : "+super.salary);
	}

}
