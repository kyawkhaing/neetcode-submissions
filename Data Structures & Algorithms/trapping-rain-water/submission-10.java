class Solution {
    public int trap(int[] height) {
        if(height.length<3) return 0;
        int maxLeft=0,maxRight=0,l=0,r=height.length-1;
        int sum = 0;
        int current =0;
        char currentSide = '1';

        if(maxLeft<maxRight || maxLeft==maxRight){
                current=l;
                currentSide='l';

            }else if(maxLeft>maxRight){
                current=r;
                currentSide='r';
            }


        while(l<r){
            
            int countWater = Math.min(maxLeft,maxRight) - height[current] ;
            //System.out.println("current: "+current);
            //System.out.println("countWater: "+countWater);
            //System.out.println("ML: "+maxLeft+" MR: "+maxRight);

            sum = sum + (countWater>0?countWater:0);

            if(currentSide == 'l'){
                maxLeft = Math.max(maxLeft,height[current]);
            }else if(currentSide == 'r'){
                maxRight = Math.max(maxRight,height[current]);
            }

           if(l<r && (maxLeft<maxRight || maxLeft==maxRight)){
                if(l == current) l++;
                current=l;
                currentSide='l';

            }else if(maxLeft>maxRight && l<r){ 
                if(r == current) r--;
                current=r;
                currentSide='r';
            }
        }

        return sum;
        

    }
}
