class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int size = position.length;
        int[][] matrix = new int[size][2];
        for(int i = 0; i < size; i++){
            matrix[i][0] = position[i];
            matrix[i][1] = speed[i];
        }

        Arrays.sort(matrix, (a,b) -> Integer.compare(a[0], b[0]));
        int result = 0;
        double slowest = 0;
        for(int i = size - 1 ; i >= 0; i--){
           double time = (double) (target - matrix[i][0]) / matrix[i][1];
           if(time > slowest){
            result++;
            slowest = time;
           }
        }
        return result;
    }
}