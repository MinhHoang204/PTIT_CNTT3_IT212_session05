package ra.demo.bai1;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PersonalIncomeTaxCalculator {
    private static final BigDecimal PERSONAL_DEDUCTION =
            new BigDecimal("11000000");

    private static final BigDecimal DEPENDENT_DEDUCTION =
            new BigDecimal("4400000");

    private static final BigDecimal INSURANCE_RATE =
            new BigDecimal("0.105");

    public static BigDecimal calculateTax(
            BigDecimal grossIncome,
            int dependents,
            boolean applyInsurance) {

        BigDecimal insurance = applyInsurance
                ? grossIncome.multiply(INSURANCE_RATE)
                : BigDecimal.ZERO;

        BigDecimal taxableIncome = grossIncome
                .subtract(PERSONAL_DEDUCTION)
                .subtract(DEPENDENT_DEDUCTION.multiply(
                        BigDecimal.valueOf(dependents)))
                .subtract(insurance);

        if (taxableIncome.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        return calculateProgressiveTax(taxableIncome)
                .setScale(0, RoundingMode.HALF_UP);
    }

    private static BigDecimal calculateProgressiveTax(
            BigDecimal income) {

        BigDecimal tax = BigDecimal.ZERO;

        BigDecimal[] limits = {
                new BigDecimal("5000000"),
                new BigDecimal("10000000"),
                new BigDecimal("18000000"),
                new BigDecimal("32000000"),
                new BigDecimal("52000000"),
                new BigDecimal("80000000")
        };

        BigDecimal[] rates = {
                new BigDecimal("0.05"),
                new BigDecimal("0.10"),
                new BigDecimal("0.15"),
                new BigDecimal("0.20"),
                new BigDecimal("0.25"),
                new BigDecimal("0.30"),
                new BigDecimal("0.35")
        };
        BigDecimal previousLimit = BigDecimal.ZERO;

        for (int i = 0; i < limits.length; i++) {
            if (income.compareTo(previousLimit) > 0) {
                BigDecimal taxablePart =
                        income.min(limits[i])
                                .subtract(previousLimit);

                tax = tax.add(
                        taxablePart.multiply(rates[i]));
            }

            previousLimit = limits[i];
        }

        if (income.compareTo(limits[limits.length - 1]) > 0) {
            BigDecimal remaining =
                    income.subtract(
                            limits[limits.length - 1]);

            tax = tax.add(
                    remaining.multiply(rates[6]));
        }

        return tax;
    }

    public static void main(String[] args) {
        BigDecimal income =
                new BigDecimal("30000000");

        BigDecimal tax =
                calculateTax(income, 1, false);

        System.out.println(
                "Thuế TNCN phải nộp: "
                        + tax.toPlainString()
                        + " VND");
    }
}