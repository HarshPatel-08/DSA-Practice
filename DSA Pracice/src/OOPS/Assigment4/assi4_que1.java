package OOPS.Assigment4;

public class assi4_que1 {
    public static void main(String[] args) {
        Employee[] employees=new Employee[6];
        employees[0] =new  Employee(1,"Harsh",10000,jobTitle.Principal);
        employees [1]=new Employee(2,"Alish",30000,jobTitle.HOD);
        employees [2]=new Employee(3,"vishal",3000,jobTitle.Prof);
        employees [3]=new Employee(4,"Ashish",5000,jobTitle.Peon);
        employees [4]=new Employee(5,"xyz",30000,jobTitle.Principal);
        employees [5]=new Employee(6,"pqr",45000,jobTitle.Prof);


        Employee.TitleWiseTotalSalary(employees);
    }
}
class Employee{
    int EmpId;
    String Name;
    int Salary;
    jobTitle JobTitle;

    public Employee(int empId, String name,int Salary, jobTitle jobTitle) {
        this.EmpId = empId;
        this.Salary=Salary;
        this.Name = name;
        this.JobTitle = jobTitle;
    }

    public jobTitle getJobTitle() {
        return JobTitle;
    }

    public static void TitleWiseTotalSalary(Employee [] employee){
        double PeonTotal = 0;
        double ProfTotal = 0;
        double PrincipalTotal = 0;
        double HodTotal = 0;
        for(Employee emp:employee) {
            switch (emp.getJobTitle()) {
                case Principal:
                    PrincipalTotal += emp.Salary;
                    break;
                case Prof:
                    ProfTotal += emp.Salary;
                    break;
                case HOD:
                    HodTotal += emp.Salary;
                    break;
                case Peon:
                    PeonTotal += emp.Salary;
            }
        }
        System.out.println("PeonTotal : " + PeonTotal);
        System.out.println("ProfTotal : "+ ProfTotal);
        System.out.println("PrincipalTotal : "+PrincipalTotal);
        System.out.println("HodTotal : "+HodTotal);
    }
}
enum jobTitle{
    Peon, Prof, HOD, Principal
}