class Solution {
    public boolean isPalindrome(String s) {
        String str = s.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < str.length() ; i++){
            char  ch = str.charAt(i);
            int c = (int)ch;
            if(c >= 97 && c <=122 || (c >= 48 && c <= 57)){//48 to 57 are digit 
                sb.append(ch);
            }
        }
        //sb hai to ab isme check karege palindeome 
        int i = 0;
        int j = sb.length()-1;
        while(i < j){
            if(sb.charAt(i) != sb.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}