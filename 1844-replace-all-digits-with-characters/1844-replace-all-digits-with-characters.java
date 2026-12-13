class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(c-'a'>=0 && c-'a'<26) sb.append(c);
            else sb.append((char)(sb.charAt(sb.length()-1)+(c-'0')));
        }
        return sb.toString();
    }
}