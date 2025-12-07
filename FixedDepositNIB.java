import java.util.Scanner;


/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author Aashra Singh
 * @version v1.0
 */
public class FixedDepositNIB
{
    public static void main(String[] args){
         Scanner input = new Scanner(System.in);
        
        final double FEE_RATE = 0.005; 
        final int COMPOUNDING_FREQUENCY = 12; 

        boolean continueCalculations = true;

        while (continueCalculations) {
            System.out.println("New FD Calculation");

            
            double principal;
            while (true) {
                System.out.print("Enter principal amount (Rs 1000 min): ");
                principal = input.nextDouble();
                if (principal >= 1000) {
                    break;
                }
                System.out.println("Error: Minimum deposit is Rs 1000.");
            }

            
            double annualRatePercent;
            while (true) {
                System.out.print("Enter annual interest rate (8-12%): ");
                annualRatePercent = input.nextDouble();
                if (annualRatePercent >= 8 && annualRatePercent <= 12) {
                    break;
                }
                System.out.println("Error: Interest rate must be between 8% and 12% .");
            }
            double annualRateDecimal = annualRatePercent / 100.0; 

            int years;
            while (true) {
                System.out.print("Enter duration in years (maximum 5 years): ");
                years = input.nextInt();
                if (years >= 1 && years <= 5) {
                    break;
                }
                System.out.println("Error: Maximum duration is 5 years.");
            }

            
            int totalMonths = years * COMPOUNDING_FREQUENCY;
            // A = P * (1 + r/n)^(n*t)
            double maturityAmount = principal * Math.pow((1 + annualRateDecimal / COMPOUNDING_FREQUENCY), (totalMonths));
            double processingFeeAmount = maturityAmount * FEE_RATE;
            double finalAmount = maturityAmount - processingFeeAmount;

            
            System.out.println("\nCalculation Results:");
            System.out.printf("Principal (P): Rs %.2f\n", principal);
            System.out.printf("Annual Rate: %.2f%%\n", annualRatePercent);
            System.out.printf("Duration: %d years\n", years);
            System.out.printf("Maturity Amount: Rs %.2f\n", maturityAmount);
            System.out.printf("Processing Fee: Rs %.2f\n", processingFeeAmount);
            System.out.printf("Final Amount: Rs %.2f\n\n", finalAmount);

            
            while (true) {
                System.out.print("Do you want to perform another calculation? (Y/N): ");
                
                input.nextLine(); 
                String response = input.nextLine().trim().toUpperCase();

                if (response.equals("N")) {
                    continueCalculations = false; 
                    break; 
                } else if (response.equals("Y")) {
                    break; 
                } else {
                    System.out.println("Invalid input. Please enter 'Y' or 'N'.");
                }
            }
        }
        input.close();
        System.out.println("Program finished.");
    }
    }