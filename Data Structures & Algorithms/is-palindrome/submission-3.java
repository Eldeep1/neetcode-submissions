class Solution {
    public boolean isPalindrome(String s) {
        String transformedString = s.trim().toLowerCase().replaceAll("[^a-z0-9]","");
        for (int i = 0; i < transformedString.length()/2; i++) {
            if(transformedString.charAt(i)!=transformedString.charAt(transformedString.length()-1-i)){
                return false;
            }
        }
        return true;
    }
}
