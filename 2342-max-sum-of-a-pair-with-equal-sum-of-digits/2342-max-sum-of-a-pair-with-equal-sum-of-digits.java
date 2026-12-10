class Solution {
    public int maximumSum(int[] nums) {
        Map<Integer,Queue<Integer>> mp = new HashMap<>();
        for(int n : nums){
            int k = sum(n);
            if(!mp.containsKey(k)){
                mp.put(k,new PriorityQueue<>(Collections.reverseOrder()));
            }
            mp.get(k).offer(n);
        }
        int max = -1;
        for(int n : mp.keySet()){
            if(mp.get(n).size() > 1){
                max = Math.max(max,mp.get(n).poll()+mp.get(n).poll());
            }
        }
        return max;
    }
    int sum(int n){
        int sum = 0;
        while(n != 0){
            sum += n%10;
            n /= 10;
        }
        return sum;
    }
}