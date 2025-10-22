package Lab_Exercise_2.Question3;

public class Employee {

	int id;
	String name;
	double Basic_salary;
	double HRA;
	double Medical;
	double PF;
	double PT;
	double NetSalary;
	double GrossSalary;
	
	public Employee() {
		id = 21;
		name = "Uday";
		Basic_salary = 60000;
		HRA = 2300;
		Medical = 2500;
		PF = 5000;
		PT = 3000;
	}
	
	public Employee(int id, String name, double Basic_salary, double HRA, double Medical, double PT, double PF) {
		this.id = id;
		this.name = name;
		this.Basic_salary = Basic_salary;
		this.HRA = HRA;
		this.Medical = Medical;
		this.PT = PT;
		this.PF = PF;
	}
	
	public void Calculate_GrossSalary() {
		GrossSalary =  Basic_salary+HRA+Medical;
	}
	
	public void Calculate_NetSalary() {
		NetSalary = GrossSalary-(PT+PF);
	}
	
	public String toString() {
		return "EMP_ID: "+id+"\n"
				+"EMP_NAME: "+name+"\n"
				+"Basic Salary: "+Basic_salary+"\n"
				+"PF: "+PF+"\n"
				+"PT: "+PT+"\n"
				+"HRA: "+HRA+"\n"
				+"MEDICAL: "+Medical+"\n"
				+"Gross Salary: "+GrossSalary+"\n"
				+"NetSalary: "+NetSalary;
	}
}
