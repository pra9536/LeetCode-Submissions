class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> st = new HashSet<>();
        
        StringBuilder sb = new StringBuilder("");
        int left=0;
        
        Set<String> list=new HashSet<>();
        for(int i=0; i<s.length();i++){
          char ch=s.charAt(i);
          sb.append(ch);
          
          if(sb.length()>10){
            sb.deleteCharAt(0);
            if(st.contains(sb.toString())){
              list.add(sb.toString());
            }
 }             
          
          if(sb.length()==10){
            st.add(sb.toString());
          }
        }
 
 return new ArrayList<>(list);         
    }
}