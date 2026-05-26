// FinancialCalculator.java
public class FinancialCalculator {
    public static void main(String[] args) {
        System.out.println("=== FINANCIAL CALCULATIONS ===\n");
        
        // Simple Interest
        double principal = 10000.0;
        double rate = 5.5;
        int time = 3;
        double simpleInterest = (principal * rate * time) / 100;
        System.out.printf("1. Simple Interest\n");
        System.out.printf("   Principal: $%.2f, Rate: %.1f%%, Time: %d years\n", 
                         principal, rate, time);
        System.out.printf("   Simple Interest: $%.2f\n", simpleInterest);
        System.out.printf("   Total Amount: $%.2f\n\n", principal + simpleInterest);
        
        // Compound Interest
        double compoundInterest = principal * Math.pow(1 + (rate/100), time) - principal;
        double totalAmount = principal * Math.pow(1 + (rate/100), time);
        System.out.printf("2. Compound Interest (Annual Compounding)\n");
        System.out.printf("   Principal: $%.2f, Rate: %.1f%%, Time: %d years\n", 
                         principal, rate, time);
        System.out.printf("   Compound Interest: $%.2f\n", compoundInterest);
        System.out.printf("   Total Amount: $%.2f\n\n", totalAmount);
        
        // EMI Calculation (Loan)
        double loanAmount = 500000.0;
        double annualRate = 8.5;
        int months = 60;
        double monthlyRate = annualRate / (12 * 100);
        double emi = loanAmount * monthlyRate * Math.pow(1 + monthlyRate, months) 
                     / (Math.pow(1 + monthlyRate, months) - 1);
        System.out.printf("3. EMI Calculator (Loan)\n");
        System.out.printf("   Loan Amount: $%.2f, Rate: %.1f%%, Tenure: %d months\n", 
                         loanAmount, annualRate, months);
        System.out.printf("   Monthly EMI: $%.2f\n", emi);
        System.out.printf("   Total Payment: $%.2f\n", emi * months);
        System.out.printf("   Total Interest: $%.2f\n\n", (emi * months) - loanAmount);
        
        // Profit/Loss Calculation
        double costPrice = 750.0;
        double sellingPrice = 925.0;
        double profitLoss = sellingPrice - costPrice;
        double profitLossPercent = (profitLoss / costPrice) * 100;
        System.out.printf("4. Profit/Loss Calculator\n");
        System.out.printf("   Cost Price: $%.2f, Selling Price: $%.2f\n", costPrice, sellingPrice);
        if (profitLoss > 0) {
            System.out.printf("   Profit: $%.2f (%.2f%%)\n", profitLoss, profitLossPercent);
        } else if (profitLoss < 0) {
            System.out.printf("   Loss: $%.2f (%.2f%%)\n", -profitLoss, -profitLossPercent);
        } else {
            System.out.println("   No Profit, No Loss");
        }
        
        // Discount Calculation
        double originalPrice = 1200.0;
        double discountPercent = 15;
        double discountAmount = originalPrice * discountPercent / 100;
        double finalPrice = originalPrice - discountAmount;
        System.out.printf("\n5. Discount Calculator\n");
        System.out.printf("   Original Price: $%.2f\n", originalPrice);
        System.out.printf("   Discount: %.1f%%\n", discountPercent);
        System.out.printf("   Discount Amount: $%.2f\n", discountAmount);
        System.out.printf("   Final Price: $%.2f\n", finalPrice);
    }
}
