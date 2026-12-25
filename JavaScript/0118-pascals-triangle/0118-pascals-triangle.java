class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i<numRows; i++) {
         List<Integer> temp = new ArrayList<>();

         temp.add(1);

         List<Integer> list = new ArrayList<>();

         if(ans.size() > 0) {
            list = ans.get(ans.size()-1);
         }
         for(int j = 1; j<list.size(); j++) {
            temp.add(list.get(j-1) + list.get(j));
         }

         if(i != 0)
         temp.add(1);

         ans.add(new ArrayList<>(temp));
        }
        return ans;
    }
}