class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<Integer>list=new ArrayList<>();
        List<List<Integer>>ans=new ArrayList<>();
        sub(nums,0,list,ans);
        return ans;
    }
    public void sub(int[] nums,int i,ArrayList<Integer>list,List<List<Integer>>ans){
        if(i==nums.length){
            ans.add(new ArrayList(list));
            return;
        }
        list.add(nums[i]);
        sub(nums,i+1,list,ans);
        list.remove(list.size()-1);
        sub(nums,i+1,list,ans);
    }
}