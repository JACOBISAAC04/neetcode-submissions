class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=piles[0];
        for(int i=1;i<piles.length;i++){
            r=Math.max(r,piles[i]);
        }
        int res=r;
        while(l<=r){
            int k=(l+r)/2;
            long tottime=0;
            for(int p:piles){
                tottime+=Math.ceil((double)p/k);
            }
            if(tottime<=h){
                res=k;
                r=k-1;
            }
            else{
                l=k+1;
            }
        }
        return res;
    }
}
