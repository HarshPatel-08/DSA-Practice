package OOPS.Assigment4;

public class assi4_que2 {
    public static void main(String[] args) {
        SalarySlip[] salary = {
                new SalarySlip(1001,"abc",15260,month.january),
                new SalarySlip(1001,"abc",20000,month.february),
                new SalarySlip(1001,"abc",21500,month.march),
                new SalarySlip(1001,"abc",16200,month.april),
                new SalarySlip(1001,"abc",25650,month.may),
                new SalarySlip(1001,"abc",23450,month.june),

                // emp 2 (6 months)
                new SalarySlip(1002,"bcd",12500,month.january),
                new SalarySlip(1002,"bcd",21200,month.february),
                new SalarySlip(1002,"bcd",18400,month.march),
                new SalarySlip(1002,"bcd",10600,month.april),
                new SalarySlip(1002,"bcd",20150,month.may),
                new SalarySlip(1002,"bcd",11900,month.june),

                // emp 3
                new SalarySlip(1003,"cde",14000,month.january),
                new SalarySlip(1003,"cde",12000,month.february),
                new SalarySlip(1003,"cde",16230,month.march),
                new SalarySlip(1003,"cde",18700,month.april),
                new SalarySlip(1003,"cde",19000,month.may),
                new SalarySlip(1003,"cde",23000,month.june),

                // emp 4
                new SalarySlip(1004,"def",12300,month.january),
                new SalarySlip(1004,"def",15600,month.february),
                new SalarySlip(1004,"def",25000,month.march),
                new SalarySlip(1004,"def",14900,month.april),
                new SalarySlip(1004,"def",10000,month.may),
                new SalarySlip(1004,"def",15190,month.june),

                // emp 5
                new SalarySlip(1005,"efg",16030,month.january),
                new SalarySlip(1005,"efg",12000,month.february),
                new SalarySlip(1005,"efg",16300,month.march),
                new SalarySlip(1005,"efg",18500,month.april),
                new SalarySlip(1005,"efg",24000,month.may),
                new SalarySlip(1005,"efg",14320,month.june),

                // emp 6
                new SalarySlip(1006,"fgh",6200,month.january),
                new SalarySlip(1006,"fgh",15000,month.february),
                new SalarySlip(1006,"fgh",14000,month.march),
                new SalarySlip(1006,"fgh",21500,month.april),
                new SalarySlip(1006,"fgh",18650,month.may),
                new SalarySlip(1006,"fgh",31580,month.june)};
        SalarySlip.top2(salary);
    }
}
class SalarySlip {
    int empId;
    String name;
    int salary;
    month Month;

    public SalarySlip(int empId, String name, int salary, month month) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        this.Month = month;
    }

    public static void top2(SalarySlip[] salary) {

        for (month m : month.values()) {

            SalarySlip firstmax = null;
            SalarySlip secondmax = null;

            for (SalarySlip s : salary) {

                if (s.Month == m) {

                    if (firstmax == null || s.salary > firstmax.salary) {
                        secondmax = firstmax;
                        firstmax = s;
                    } else if (secondmax == null || s.salary > secondmax.salary) {
                        secondmax = s;
                    }
                }
            }

            System.out.println("\nTop 2 salaries in " + m + ":");

            if (firstmax != null)
                System.out.println("1. EmpID: " + firstmax.empId + ", Name: " + firstmax.name + ", Salary: " + firstmax.salary);

            if (secondmax != null)
                System.out.println("2. EmpID: " + secondmax.empId + ", Name: " + secondmax.name + ", Salary: " + secondmax.salary);
        }
    }

}


enum month{
    january,february , march,april,may,june
}