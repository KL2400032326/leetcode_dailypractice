class Solution {
    List<List<Integer>> l=new ArrayList<>();
    public  void swapOrnot(int a[],int idx){
        if(idx==a.length){
            List<Integer> l1=new ArrayList<>();
            for(int i=0;i<a.length;i++){
                l1.add(a[i]);
            }
            l.add(l1);
            return ;
        }
        for(int i=idx;i<a.length;i++){
            int temp=a[i];
            a[i]=a[idx];
            a[idx]=temp;
            swapOrnot(a,idx+1);
            temp=a[i];
            a[i]=a[idx];
            a[idx]=temp;
        }

    }
    public List<List<Integer>> permute(int[] nums) {
        swapOrnot(nums,0);
        return l;
    }
}