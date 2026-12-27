class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();

        for(Integer bulb : bulbs){
            if(result.contains(bulb)){
                result.remove(bulb);
            } else{
                result.add(bulb);
            }
        }
        Collections.sort(result);
        return result;
    }
}