class Solution {
    public static void  generate(int nums[] ,List<Integer>cur,List<List<Integer>> res,int i){
              if(nums.length==i){
                res.add(new ArrayList<>(cur));
                return ;
              }
              cur.add(nums[i]);
              generate(nums,cur,res,i+1);
              cur.remove(cur.size()-1);
              generate(nums,cur,res,i+1);
    }
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> res= new ArrayList<>();
        generate(nums,new ArrayList<>(),res,0);
        return res;
    }
}