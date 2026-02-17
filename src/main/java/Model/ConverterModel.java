package model;

public class ConverterModel {

    // проц ту кэф
    public double percentToDecimal(double percent) {
        if (percent <= 0) return 0;
        return round(100.0 / percent);
    }

    // проц ту дробь
    public double percentToFraction(double percent) {
        return round(percent / 100.0);
    }

    // дробь ту проц
    public double fractionToPercent(double fraction) {
        return round(fraction * 100.0);
    }

    // кэф ту проц
    public double decimalToPercent(double decimal) {
        if (decimal <= 0) return 0;
        return round(100.0 / decimal);
    }

    // кэф ту дробь
    public double decimalToFraction(double decimal) {
        if (decimal <= 0) return 0;
        return round(1.0 / decimal);
    }

    // дробь ту кэф
    public double fractionToDecimal(double fraction) {
        if (fraction <= 0) return 0;
        return round(1.0 / fraction);
    }

    private double round(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }
}