class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    Map<Integer,Integer>mp=new HashMap<>();
    for(int i=0;i<nums.length;i++){
    
        mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);  }
    PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
    for(int ky:mp.keySet()){
     pq.add(new int[]{mp.get(ky),ky});
     if(pq.size()>k) pq.poll();
    }
    int[] ans=new int[k];
    int idx=0;
    while(!pq.isEmpty()){

        ans[idx++]=pq.peek()[1];
        pq.poll();
    }
    
    return ans;
    }
}