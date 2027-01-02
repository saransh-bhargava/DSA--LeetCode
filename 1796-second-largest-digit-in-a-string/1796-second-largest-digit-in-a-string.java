class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                int val = ch - '0';
                if(pq.contains(val)) continue;
                else if(pq.size() < 2) pq.add(val);
                else if(pq.peek() < val) {
                    pq.poll();
                    pq.add(val);
                } 
            } 
        }
        return (pq.size() < 2) ? -1 : pq.peek();
    }
}