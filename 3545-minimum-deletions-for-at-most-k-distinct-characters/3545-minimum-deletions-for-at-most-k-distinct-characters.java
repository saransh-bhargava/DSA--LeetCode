class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        Map<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue();
        for(char ch : map.keySet()){
            heap.add(map.get(ch));
        }
        int deletions = 0;
        while(heap.size() > k){
            deletions += heap.poll();
        }
        return deletions;
    }
}