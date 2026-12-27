class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        for(Integer num: bulbs){
            if(list.contains(num)){
                list.remove(num);
            }else{
                list.add(num);
            }
        }

        Collections.sort(list);
        return list;
    }
}