class FindMaxAverage {
    public double findMaxAverage(int[] nums, int k) {
        int initialWindowSum = 0;
        
        // Calculate the initial window sum
        for (int i = 0; i < k; i++){
            initialWindowSum += nums[i];
        }
        int maxWindowSum = initialWindowSum;
        for (int i = k; i < nums.length; i++){
            initialWindowSum = initialWindowSum - nums[i-k] + nums[i];
            maxWindowSum = Math.max(maxWindowSum, initialWindowSum);
        }

        return (double) maxWindowSum / k ;
    }
}
