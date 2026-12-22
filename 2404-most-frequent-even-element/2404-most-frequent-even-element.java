class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>(); 
        int freq = 0;
        int res = -1;
        for(int i =0 ; i<nums.length; i++){
            if(nums[i] % 2 == 0)
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            int num = entry.getKey();
            int count = entry.getValue();

            if(count > freq){
                freq = count;
                res = num;
            } 
            else if(count == freq && num < res){
                res = num;
            }
        }
return res;
        
    }
}