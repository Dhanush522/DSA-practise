public class Daytwo9sep2025 {
    public int  linearSearch(int [] arr ,int target){ // this search staright from start to end 
      
        for (int i = 0; i < arr.length; i++) {
           
            if(arr[i] == target){
               return i ;
            }
            
        }
        return -1 ; // here -1 means not found
       
    }
     public int  BinarySearch(int [] arr ,int target){ // this search logarithmic way depends upon  target and it must be sorted to find. 
        int start=0, end=arr.length-1;

        while(start< end ){
            int mid = start +(end - start)/2;
            if(arr[mid] == target){
                return mid;
            }else if( arr[mid]< target) {
                end =mid ;
            }
            else{
                start = mid +1 ;
            }
        }
       return -1 ;  // here -1 means not found 
    }
}
