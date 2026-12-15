class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int i=0,j=i;
        List<String> result=new ArrayList<>();
        while(i<str.length()){
            while(j<str.length() && str.charAt(j)!='#') j++;
            int len=Integer.parseInt(str.substring(i,j));
            i=j+1;
            j=i+len;
            result.add(str.substring(i,j));
            i=j;
        }
        return result;
    }
}
