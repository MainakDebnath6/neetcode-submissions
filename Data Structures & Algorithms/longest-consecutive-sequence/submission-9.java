class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> st=new HashSet<>();
        for(int num:nums){
            st.add(num);
        }
        int longest=0;
        int length=0;
        for(int num:nums){
            if(st.contains(num-1)) continue;
            length=1;
            while(st.contains(num+length)) length++;
            longest=Math.max(longest,length);
        }
        return longest;
    }
}
