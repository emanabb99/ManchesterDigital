public class SalaryCalculator {
    public double salaryCalculator1(boolean taxYearEnded, int baseSalary, int numberOfSales, double bonus, double commissionRate) {
        //static is used when you don't need to create an instance of a class to use the method
        double totalSalary = 0;
        if (taxYearEnded) {
            totalSalary = baseSalary + (numberOfSales * commissionRate);
            if (numberOfSales > 500) {
                totalSalary += bonus;
            }
        }
        return totalSalary;
    }
}
