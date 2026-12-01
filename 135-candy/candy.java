class Solution {
    public int candy(int[] ratings) {
        int res[] =new int[ratings.length];
        Arrays.fill(res,1);
        int ans=0;
        for(int i=1;i<ratings.length;i++){
            if(ratings[i]>ratings[i-1]){
                res[i]=res[i-1]+1;
            }
        }
        for(int j=ratings.length-2;j>=0;j--){
            if(ratings[j]>ratings[j+1]){
                res[j]=Math.max(res[j],res[j+1]+1);
            }
        }
        for(int k=0;k<ratings.length;k++){

            ans+=res[k];
        }
        return ans;
    }
}