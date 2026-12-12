class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int l = 0;
        int r = numbers.length - 1;
        while(l<r){
            int sum = numbers[l] + numbers[r];
            if(sum == target) return new int[]{l+1, r+1};
            else if(sum < target){l++;}
            else r--;
        }

        return new int[]{-1,-1};

        // HashMap<Integer, Integer> map = new HashMap<>();
        // for(int i = 0; i < numbers.length; i++){
        //     int find  = target - numbers[i];

        //     if(map.containsKey(find)){
        //         return new int[]{map.get(find)+1,i+1};
        //     }

        //     map.put(numbers[i], i);
        // }
        // return new int[]{-1,-1};
     }
}