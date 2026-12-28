class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] visited = new boolean[n];

        for(int i =0 ; i<n ; i++){
            int idx = i;
            int num = lights[i];

            if(num != 0 ){
                int left = Math.max(0,idx-num);
                int right = Math.min(n -1,idx+num);

                diff[left]++;
                diff[right+1]--;
            }
        }
        int sum =0;
        for(int i=0;i<n; i++){
            sum+= diff[i];

            if(sum > 0){
                visited[i] = true;
            }
        }

        int count = 0;
        for(int i = 0;i < n ;i++){
            if(visited[i] == false){
                count++;
                i+=2;
            }
        }

        return count;
    }
}