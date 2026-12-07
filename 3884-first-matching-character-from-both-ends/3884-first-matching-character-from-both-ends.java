class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        char c[] = s.toCharArray();
        int i=0,j=n-i-1;
        while(i<=j){
            if(c[i]!=c[j]){
                i++;
                j--;
            }else{
                return i;
            }

        }
        return -1;
    }
}