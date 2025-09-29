public class PFcalculator {
    public static void main(String[] args) {

        //PF Calculator

        double basicSalary=70000;
        double interestRate=0.12;
        double employeePF=interestRate * basicSalary;
        double employerPF=interestRate * basicSalary;
        double totalPF = employeePF + employerPF;
        System.out.println("Employee's PF Contribution "+ employeePF);
        System.out.println("Employer's PF Contribution "+ employerPF);
        System.out.println("Total PF Contribution "+ totalPF);

       


        }
        }
