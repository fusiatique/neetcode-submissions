class Solution {
    public boolean isPalindrome(String s) {
        String lower = s.toLowerCase();
        int l = 0;
        int r = s.length()-1;
        while (l <= r) {
            if (!Character.isLetterOrDigit(lower.charAt(l))) {
                l++;
                continue;
            }
            if (!Character.isLetterOrDigit(lower.charAt(r))) {
                r--;
                continue;
            }
            if (lower.charAt(r) == lower.charAt(l)) {
                r--;
                l++;
                continue;
            } else {
                return false;
            }
        }
        return true;
    }
}
