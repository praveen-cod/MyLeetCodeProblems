class Solution {
    public int countSpecialIntegers(int[] nums) {
        Map<Integer,List<Integer>> mp = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            if(!mp.containsKey(nums[i])) mp.put(nums[i],new ArrayList<>());
            mp.get(nums[i]).add(i);
        }
        int c = 0;
        for(List<Integer> l : mp.values()){
            if(l.size() >= 3){
                int val = Math.abs(l.get(0)-l.get(1));
                int i = 1;
                for(;i<l.size()-1;i++){
                    if(val != (Math.abs(l.get(i)-l.get(i+1)))) break;
                }
                if(i+1 == l.size()) c++;
            }
        }
        IO.println(mp);
        return c;
    }
}