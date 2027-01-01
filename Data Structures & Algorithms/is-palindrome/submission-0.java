class Solution {
    public boolean isPalindrome(String s) {
        StringBuffer result = new StringBuffer();

        for(char c: s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                result.append(Character.toLowerCase(c));
            }
        }

        return result.toString().equals(result.reverse().toString());
    }
}
