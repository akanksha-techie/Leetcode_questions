class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < bulbs.size(); i++){
            int count = 0;
            for(int j = 0; j < bulbs.size(); j++){
                if(bulbs.get(i).equals(bulbs.get(j))){
                    count++;
                }
            }
            if(count % 2 != 0 && !list.contains(bulbs.get(i))){
                list.add(bulbs.get(i));
            }
        }
        Collections.sort(list);
        return list;
    }
}