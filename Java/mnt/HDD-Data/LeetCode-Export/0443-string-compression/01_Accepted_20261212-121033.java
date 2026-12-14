class Solution {
    public int compress(char[] chars) {
          int n=chars.length;
        int index=0;
        int i=0;
        while(i<n){
            char curr_char=chars[i];
            int count=0;
            while(i<n&&chars[i]==curr_char){
                count++;
                  i++;
            }
            chars[index]=curr_char;
            index++;
            if(count>1){
                String str=String.valueOf(count);
                for(int k=0;k<str.length();k++){
                    chars[index]=str.charAt(k);
                    index++;
                }
            }
        }
        return index;
    }
}