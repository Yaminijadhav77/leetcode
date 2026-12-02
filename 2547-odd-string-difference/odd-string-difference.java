class Solution {
    public String oddString(String[] words) {
       int alldiff[][]=new int[words.length][words[0].length()-1];
       for(int i=0;i<words.length;i++){
        String str=words[i];
        for(int j=0;j<str.length()-1;j++){
            int diff=str.charAt(j+1)-str.charAt(j);
            alldiff[i][j]=diff;
        }
       }
         int count=0;
         for(int i=0;i<alldiff.length;i++){
            count=0;
            for(int j=0;j<alldiff.length;j++){
            if(Arrays.equals(alldiff[i],alldiff[j])) {
                count++;
            }
         }
         if(count==1){
            return words[i];
         }
    }
    return "";
}
    }
