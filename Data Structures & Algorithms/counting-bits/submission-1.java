class Solution {
    public int[] countBits(int n) {
        int[] output = new int[n + 1];
        //idea: bruteforce....
        //another idea: 110101 >> 11010
        // o[i] = o[i >> 1] + 1/0 - depending on last bit

        for (int i = 1; i <=n; i++) {
            // 1 -> 0 
            // 0 -> 0
            // 2 -> 1
            // 3 -> 1
            output[i] = output[i >> 1] + (i & 1);   
        } 

        return output; 
    }
}
