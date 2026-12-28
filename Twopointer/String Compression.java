class Solution {
    public int compress(char[] chars) {
        int i=0,j=0,n=chars.length;
        while(i<n){
            int count=1;
            while(i+1<n&&chars[i]==chars[i+1]){
                count++;
                i++;
            }
            chars[j]=chars[i];
            j++;
            if(count>1){
                String cntstr=String.valueOf(count);
                for(int k=0;k<cntstr.length();k++){
                    chars[j]=cntstr.charAt(k);
                    j++;
                }
            }
            i++;
        }
        return j;
    }
}
