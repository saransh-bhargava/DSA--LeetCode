class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        if (digits[n - 1] == 9) {
            boolean allNine = true;
            digits[n - 1] = 0;
            for (int i = n - 2; i >= 0; i--) {
                allNine = allNine && (digits[i] == 9);
                if(digits[i] == 9){
                    digits[i] = 0;
                }else{
                    digits[i]++;
                    break;
                }
            }

            if(allNine){
                int[] arr = new int[n + 1];
                arr[0] = 1;
                return arr;
            }
        }else{
            digits[n - 1]++;
        }
        return digits;

    }
}