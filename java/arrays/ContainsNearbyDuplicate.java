import java.util.HashMap;

public class ContainsNearbyDuplicate {

    public boolean containsNearbyDuplicate(int nums[], int k){
        HashMap<Integer, Integer> indexToValue = new HashMap<>();
        for (int i =0; i < nums.length; i++){
            if (indexToValue.containsKey(nums[i])){
                int prevIndexForThePreviousValue = indexToValue.get(nums[i]);
                if (i - prevIndexForThePreviousValue <= k){
                    return true;
                }
            }
            indexToValue.put(nums[i], i);
        }
        return false;
    }
    
}
