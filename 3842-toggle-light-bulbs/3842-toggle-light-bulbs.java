class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Boolean> map=new HashMap<>();
        for(int item:bulbs){
            if(map.containsKey(item)){
                continue;
            }
            else{
                map.put(item,false);
            }
        }
        for(int i:bulbs){
            if(!map.get(i)){
                map.put(i,true);
            }
            else{
                map.put(i,false);
            }
        }
        List<Integer> list=new ArrayList<>();
        for(Map.Entry<Integer,Boolean> entry : map.entrySet()){
            if(entry.getValue()){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}