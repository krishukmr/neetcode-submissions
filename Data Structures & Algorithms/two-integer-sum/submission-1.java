class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int [] arr = new int[2];
        for(int i = 0;i<n;i++){
            for(int a =i+1;a<n;a++){
                if(nums[i]+nums[a]==target){
                    if(!(i==a)){
                        arr[0]=i;
                        arr[1]=a;
                    }
                }
            }
        }
        Arrays.sort(arr);
        return arr;
    }
}
