package com.dev.report.utility;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

public class BahtEng {
    //~ Static fields/initializers ·············································

    private static final String[] NUMBER_SCALES = {
            "Million", "Ten", "Hundred ",
            "Thousand ", "Ten Thousand ", "Hundred Thousand ", ""
    };

    private static final String[] DIGIT_WORDS = {
            "Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"
//            "Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen",
//            "twenty-","thirty-","forty-","fifty-","Sixty-","Seventy-","Eighty-","Ninety-"
    };

    //~ Instance fields ························································

    private BigDecimal amount;
    private String amountText;

    //~ Constructors ···························································

    public BahtEng(double amount)
    {
        this.amount = new BigDecimal(amount);
    }

    public BahtEng(float amount)
    {
        this.amount = new BigDecimal(amount);
    }

    public BahtEng(int amount)
    {
        this.amount = new BigDecimal(amount);
    }

    public BahtEng(long amount)
    {
        this.amount = new BigDecimal(amount);
    }

    public BahtEng(String amount)
    {
        this.amount = new BigDecimal(amount);
    }

    public BahtEng(Number amount)
    {
        this.amount = new BigDecimal(String.valueOf(amount));
    }

    //~ Methods ································································

    /**
     * Returns baht text.  This method triggers initialization in
     * concurrent/thread safe fashion.
     *
     * @return Baht text.
     */
    public String toString()
    {
        if (null == amountText)
        {
            synchronized (this)
            {
                if (null == amountText)
                {
                    this.amountText = getBahtEng(this.amount);
                }
            }
        }

        return this.amountText;
    }

    public static String getBahtEngByString(String amountstring)
    {
        BigDecimal amount = new BigDecimal(amountstring);
        StringBuffer buffer = new StringBuffer();
        BigDecimal absolute = amount.abs();
        int precision = absolute.precision();
        int scale = absolute.scale();
        int rounded_precision = ((precision - scale) + 2);
        MathContext mc = new MathContext(rounded_precision, RoundingMode.HALF_UP);
        BigDecimal rounded = absolute.round(mc);
        BigDecimal[] compound = rounded.divideAndRemainder(BigDecimal.ONE);
        boolean negative_amount = (-1 == amount.compareTo(BigDecimal.ZERO));

        compound[0] = compound[0].setScale(0);
        compound[1] = compound[1].movePointRight(2);

        if (negative_amount)
        {
            buffer.append("Negative");
        }

        buffer.append(getNumberText(compound[0].toBigIntegerExact()));
        buffer.append(" Baht ");

        if (0 == compound[1].compareTo(BigDecimal.ZERO))
        {
            buffer.append(" Only");
        }
        else
        {
            buffer.append(getNumberText(compound[1].toBigIntegerExact()));
            buffer.append(" Satang");
        }

        return buffer.toString();
    }

    public static String getBahtEng(BigDecimal amount)
    {
        StringBuffer buffer = new StringBuffer();
        BigDecimal absolute = amount.abs();
        int precision = absolute.precision();
        int scale = absolute.scale();
        int rounded_precision = ((precision - scale) + 2);
        MathContext mc = new MathContext(rounded_precision, RoundingMode.HALF_UP);
        BigDecimal rounded = absolute.round(mc);
        BigDecimal[] compound = rounded.divideAndRemainder(BigDecimal.ONE);
        boolean negative_amount = (-1 == amount.compareTo(BigDecimal.ZERO));

        compound[0] = compound[0].setScale(0);
        compound[1] = compound[1].movePointRight(2);

        if (negative_amount)
        {
            buffer.append("Negative");
        }

        buffer.append(getNumberText(compound[0].toBigIntegerExact()));
        buffer.append("Baht");

        if (0 == compound[1].compareTo(BigDecimal.ZERO))
        {
            buffer.append("Only");
        }
        else
        {
            buffer.append(getNumberText(compound[1].toBigIntegerExact()));
            buffer.append("Satang");
        }

        return buffer.toString();
    }

    private static String getNumberText(BigInteger number)
    {
        StringBuffer buffer = new StringBuffer();
        char[] digits = number.toString()
                .toCharArray();

        for (int index = digits.length; index > 0; --index)
        {
            int digit = Integer.parseInt(String.valueOf(digits[digits.length
                    - index]));
            String digit_text = DIGIT_WORDS[digit];
            int scale_idx = ((1 < index)
                    ? ((index - 1) % 6)
                    : 6);

            if ((1 == scale_idx) && (2 == digit))
            {
                digit_text = "Two";
            }

            if (1 == digit)
            {
                switch (scale_idx)
                {
                    case 0:
                    case 6:
                        buffer.append((index < digits.length)
                                ? "One"
                                : digit_text);

                        break;

                    case 1:
                        break;

                    default:
                        buffer.append(digit_text);

                        break;
                }
            }
            else if (0 == digit)
            {
                if (0 == scale_idx)
                {
                    buffer.append(NUMBER_SCALES[scale_idx]);
                }

                continue;
            }
            else
            {
                buffer.append(digit_text);
            }

            buffer.append(NUMBER_SCALES[scale_idx]);
        }

        return buffer.toString();
    }
}
