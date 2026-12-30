class Solution {
    public int lengthOfLongestSubstring(String s) {
        int j=0,m=0;
        Set<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
            }
            else{
            while(s.charAt(i)!=s.charAt(j)){
               set.remove(s.charAt(j));
               j++;
            }
            set.remove(s.charAt(j));
            j++;
            set.add(s.charAt(i));
            }
            m=Math.max(m,i-j+1);
        }
        return m;
    }
}