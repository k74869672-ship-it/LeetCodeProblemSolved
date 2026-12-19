class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // If the built string matches s, return true
            if (sb.toString().equals(s)) {
                return true;
            }
            
            // Early exit: if built string is already longer than s, it can never match
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}