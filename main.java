class employee
{
	String name;
	int id;
	double salary;
	
	public employee(String name, int id, double salary)
	{
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	
	public void displayDetails()
	{
		System.out.println("Employee Id:" + id);
		System.out.println("Name:" + name);		
		System.out.println("Salary:" + salary);	
	}
}
	class Manager extends employee
	{
		String department;
		double bonus;

	Manager(String name,int id, double salary,String department,double bonus)
		{
			super(name,id,salary);
			this.department= department;
			this.bonus= bonus;
		}

	@Override
		public void displayDetails()
		{
			super.displayDetails();
			System.out.println("departmemt:" + department);	
			System.out.println("bonus:" + bonus);
		}
}

class main{

	public static void main(String[]args)
	{
		Manager mgr = new Manager("dhara" , 39 , 100000 , "IT",5000);
	
		mgr.displayDetails();
	}
	}









