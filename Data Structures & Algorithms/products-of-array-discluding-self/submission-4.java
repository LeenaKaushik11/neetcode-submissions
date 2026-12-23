class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len= nums.length;
        int[] pre=new int[len];
        pre[0]=nums[0];
        for(int i=1;i<len;i++){
            pre[i] = pre[i-1]*nums[i];
        }
        int[] post=new int[len];
        post[len-1]=nums[len-1];
        for(int i=len-2;i>=0;i--){
            post[i] = post[i+1]*nums[i];
        }

        for(int i=1;i<len-1;i++){
            nums[i]=pre[i-1]*post[i+1];
        }
        nums[0]=post[1];
        nums[len-1]=pre[len-2];
        return nums;
    }
}  
