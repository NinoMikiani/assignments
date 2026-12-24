
package ge.javacourse.bank;

public class Atm {

    public static final long NOTE_STEP = 1_000;

    public static final long DAILY_LIMIT = 200_000;

    public static String checkWithdrawal(long balanceTetri, long amountTetri, long withdrawnTodayTetri) {

        if (amountTetri <= 0 || amountTetri % NOTE_STEP != 0) {
            return "INVALID_AMOUNT";
        }

        if (amountTetri > balanceTetri) {
            return "INSUFFICIENT_FUNDS";
        }

        if (withdrawnTodayTetri + amountTetri > DAILY_LIMIT) {
            return "DAILY_LIMIT";
        }

        return "OK";
    }

    public static long fee(long amountTetri, boolean ownBank) {

        if (ownBank) {
            return 0;
        }

        long calculatedFee = amountTetri / 100;

        if (calculatedFee < 100) {
            return 100;
        }

        if (calculatedFee > 1000) {
            return 1000;
        }

        return calculatedFee;
    }

    public static int notesCount(long amountTetri) {

        if (amountTetri <= 0 || amountTetri % NOTE_STEP != 0) {
            return -1;
        }

        long[] notes = {20000, 10000, 5000, 2000, 1000};

        int count = 0;

        for (long note : notes) {
            count += amountTetri / note;
            amountTetri %= note;
        }

        return count;
    }

    public static String notesBreakdown(long amountTetri) {

        if (amountTetri <= 0 || amountTetri % NOTE_STEP != 0) {
            return "";
        }

        long[] notes = {20000, 10000, 5000, 2000, 1000};

        StringBuilder result = new StringBuilder();

        for (long note : notes) {
            long count = amountTetri / note;

            if (count > 0) {

                if (result.length() > 0) {
                    result.append(" ");
                }

                result.append(note / 100).append("x").append(count);
            }

            amountTetri %= note;
        }

        return result.toString();
    }

    public static String checkPin(int correctPin, int enteredPin, int failedBefore) {

        if (failedBefore >= 3) {
            return "LOCKED";
        }

        if (correctPin == enteredPin) {
            return "OK";
        }

        if (failedBefore == 2) {
            return "LOCKED";
        }

        return "WRONG";
    }


    public static int monthsToSave(long startTetri, long targetTetri, long monthlyDepositTetri, double annualRatePercent) {

        if (startTetri >= targetTetri) {
            return 0;
        }

        long balance = startTetri;

        for (int month = 1; month <= 1200; month++) {

            balance += monthlyDepositTetri;

            balance += Math.round(balance * annualRatePercent / 100 / 12);

            if (balance >= targetTetri) {
                return month;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(checkWithdrawal(50000, 10000, 0));
        System.out.println(fee(50000, false));
        System.out.println(notesCount(28000));
        System.out.println(notesBreakdown(45000));
        System.out.println(checkPin(1234, 1234, 0));
        System.out.println(monthsToSave(10000, 50000, 10000, 5));
    }
}
