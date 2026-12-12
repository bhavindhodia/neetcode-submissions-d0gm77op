class Solution {
    public int[] twoSum(int[] numbers, int target) {
int[] resArr = {-1,-1};
        int left =0, right = numbers.length -1;
        while(left<right){
            int sum = numbers[left] + numbers[right];
            if(sum==target){
                resArr [0] = left+1;
                resArr [1] = right+1;
                return resArr;
            }
            else if(sum < target){
                left++;
            }
            else{
                right--;
            }
        }
        return resArr;       

}
}
