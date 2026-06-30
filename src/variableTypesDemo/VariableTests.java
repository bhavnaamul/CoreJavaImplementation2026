package variableTypesDemo;

public class VariableTests {
			
		 static String company="LTM";
		int EmployeeID;  //0
		String EmployeeName;//null
		
		public void display() {
			String department="QA";
			System.out.println("Company: "+company);
			System.out.println("EmployeeID: "+EmployeeID);
			System.out.println("EmployeeName: "+EmployeeName);
			System.out.println("Department: "+department);
		}
	
		static void change(int x) {
			x=20;
		}
		public static void main(String[] args) {
			int a=10;
			change(a);
			System.out.println("Value of a: "+a);
			System.out.println("-----------------------------");

			
			VariableTests emp1=new VariableTests();
			emp1.EmployeeID=101;
			emp1.EmployeeName="Bhavna";
			
			VariableTests emp2=new VariableTests();
			emp2.EmployeeID=102;
			emp2.EmployeeName="Sonia";	
			
			VariableTests.company="LTM Software Pvt Ltd";
			
			VariableTests emp3=new VariableTests();
			emp3.display();
			System.out.println("-----------------------------");

			emp1.display();
			System.out.println("-----------------------------");
			emp2.display();
		}
		

}
