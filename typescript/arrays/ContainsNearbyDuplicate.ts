function ContainsNearbyDuplicate(nums:number[], k:number):boolean{
    let valueToIndex = new Map<number, number>();
    for(let i = 0; i < nums.length; i ++){
        if (valueToIndex.has(nums[i])){
            let prevIndex = valueToIndex.get(nums[i])!;
            if (i - prevIndex <= k){
                return true;
            }
        }
        valueToIndex.set(nums[i], i);
    }
    return false;
} 