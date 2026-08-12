class Solution {
    public int strStr(String haystack, String needle) {
        char ch1[]=haystack.toCharArray();
        char ch2[]=needle.toCharArray();
        for(int i=0;i<=ch1.length-ch2.length;i++){
            boolean ischeck=true;
            for(int j=0;j<ch2.length;j++){
                    if(ch1[i+j]!=ch2[j]){
                        ischeck=false;
                        break;
                    }
            }
            if(ischeck){
                return i;
            }
            }
            return -1;
    }
    public static void main(String args[]){
        Solution sol=new Solution();
        String haystack="sadbutsad";
        String needle="sad";
        int result=sol.strStr(haystack,needle);
        System.out.println(result);
    }
}

