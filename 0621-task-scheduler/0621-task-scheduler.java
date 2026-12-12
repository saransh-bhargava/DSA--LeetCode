class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        for(char ch : tasks){
            freq[ch - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int f : freq){

            if(f > 0)  pq.offer(f);
        }
        int totalTime = 0;

        while(!pq.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            int done = 0;

            for(int i = 0; i < n + 1 && !pq.isEmpty(); i++){
                int f = pq.poll();
                if(f > 1) temp.add(f - 1);
                done++;
            }
            pq.addAll(temp);
            totalTime   += pq.isEmpty() ? done : n + 1;
            
        }
        return totalTime;
    }
}