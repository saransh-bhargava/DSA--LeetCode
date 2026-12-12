class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] arr = new int[26];
        for (char ch : tasks) arr[ch - 'A']++;

        int remaining = tasks.length;
        int totalTime = 0;

        while (remaining > 0) {
            Arrays.sort(arr);               // ascending, so the largest is at index 25
            int curr = 0;
            for (int i = 25; i >= 0 && curr < n + 1; i--) {
                if (arr[i] > 0) {
                    arr[i]--;
                    curr++;
                    remaining--;
                }
            }
            totalTime += remaining == 0 ? curr : n + 1;
        }
        return totalTime;
    }
}