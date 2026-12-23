class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>cur=new ArrayList<>();
        Arrays.sort(nums);
        helper(nums,cur,ans,new boolean[nums.length]);
        return ans;
    }
    public static void helper(int[]arr,List<Integer>cur,List<List<Integer>>ans,boolean[]visited){
        if(cur.size()==arr.length){
            ans.add(new ArrayList<>(cur));
            return;
          
}
        for(int i=0;i<arr.length;i++){
            if(visited[i])continue;
            if(i>0&&arr[i]==arr[i-1]&&!visited[i-1])continue;
            visited[i]=true;
            cur.add(arr[i]);
            helper(arr,cur,ans,visited);
            cur.removeLast();
            visited[i]=false;
        }
        return;
    }
}