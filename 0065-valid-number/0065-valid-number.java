class Solution {
    public boolean isNumber(String s) {
        s = s.trim();

        boolean digit = false;
        boolean exponent = false;
        boolean digitAfterExponent = true;
        boolean dot = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                digit = true;

                if (exponent) {
                    digitAfterExponent = true;
                }
            } else if (c == '+' || c == '-') {
                if (i > 0 &&
                    s.charAt(i - 1) != 'e' &&
                    s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (c == '.') {
                if (dot || exponent) return false;
                dot = true;
            } else if (c == 'e' || c == 'E') {
                if (!digit || exponent) return false;

                exponent = true;
                digitAfterExponent = false;
            } else {
                return false;
            }
        }

        return digit && digitAfterExponent;
    }
}