public class Dayone8Sep2025{
   public static void main(String args []){
         // 1) Traverse (print all elements)
         int arr[]={1,2,3,4,5};
         for(int i= 0 ; i<arr.length ; i++){
              System.out.println(arr[i]+",");
         }
         // 2) Find max
         if(arr.length == 0){
            //return 0 ;
         }
         int max=0;
         for(int j = 0 ;j<arr.length;j++){
            max=Math.max(max, arr[j]);
            System.out.println(max);
         }
                // 3) Reverse using two-pointer (swap)
                int left =0;
                int right=arr.length-1;
                while(left < right){
                   int temp = arr[left];
                   arr[left]=arr[right];
                   arr[right]=temp;
                }
                
   }
}