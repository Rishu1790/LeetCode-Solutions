class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int i = s.length() - 1;

        while (i >= 0) {
            // Extra spaces skip karo
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            int end = i;

            // Word ke start tak jao
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            // Right se read karne par word ulta banega
            StringBuilder word = new StringBuilder();
            for (int j = end; j > i; j--) {
                word.append(s.charAt(j));
            }

            // Word ke letters wapas seedhe karo
            word.reverse();

            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(word);
        }

        return result.toString();
    }
}