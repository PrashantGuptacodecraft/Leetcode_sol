class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n2;i++){
            int a=nums2[i];
            int j=i+1;
         
            while(j<n2 && nums2[j]<a){
                j++;
                
            }
         
            int f=-1;
            if(j<n2 &&  a<nums2[j]){
                f=nums2[j];
            }
            else {
                f=-1;
            }
            map.put(a,f);

        }
        for(int i=0;i<n1;i++){
          nums1[i]=  map.get(nums1[i]);
        }

        return  nums1;
    }
}