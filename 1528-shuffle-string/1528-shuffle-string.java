class Solution {
    public String restoreString(String s, int[] indices) {
        char arr[] = s.toCharArray();

        for(int i = 0 ; i<arr.length;i++){
            arr[indices[i]] = s.charAt(i);
        }


        // StringBuilder str = new StringBuilder();
        // for(int i =0; i<arr.length;i++){
        // str.append(arr[i]);
        // }

        // return str.toString();

        return String.valueOf(arr);
    }
}