class Solution {
    public int mySqrt(int x) {
        long left = 0 , right = x;
        if (x ==0 || x == 1){
            return x;
        }
        while(left <= right){
            long mid = (right+left)/2;
            long square = mid*mid;
            if(square == x){
                return (int) mid;
            }else if(square < x){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return (int) right;
    }
}