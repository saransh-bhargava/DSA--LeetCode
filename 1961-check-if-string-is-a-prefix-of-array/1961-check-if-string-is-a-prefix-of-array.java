class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for(String str : words){
            sb.append(str);
            if(sb.toString().equals(s)) return true;
            if(sb.length() > n) return false;
        }
        return false;
    }
}