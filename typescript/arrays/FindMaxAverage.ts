function findMaxAverage(nums: number[], k:number):number{
    let initialWindowSum = 0;
    // Calculate the sum for the initial window
    for (let i = 0; i < k ;i++){
        initialWindowSum += nums[i];
    }


    let maxSum = initialWindowSum;
    for (let i = k; i < nums.length ; i++){
        initialWindowSum += nums[i] - nums[i-k];
        maxSum = Math.max(maxSum, initialWindowSum);
    }

    return maxSum / k;
}