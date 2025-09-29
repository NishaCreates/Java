public class SalaryCalc {
    public static void main(String[] args) {
        double basicSalary = 50000; 
        double daily_allowances = 15000; 
        double tax_deductions = 5000;   

       double netSalary = basicSalary + daily_allowances - tax_deductions;

        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Daily Allowances: " + daily_allowances);
        System.out.println("Tax Deductions: " + tax_deductions);
        System.out.println("Net Salary: " + netSalary);
    }
}
