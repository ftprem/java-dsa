
//Time Complexity=O(n)

public class TwoSumII {
    public static void main(String arg[]){
        int arr[]={2,5,7,11,15};
        int target=9;
        
        int arr2[]=solution(arr, target);
       System.out.print("["+arr2[0]+","+arr2[1]+"]");


    }
    public static int[] solution(int arr[],int target){
        //Pointer 1
        int index1=0;
        //Pointer 2
        int index2=(arr.length)-1;
        
        while(index1<index2){
            int sum=arr[index1]+arr[index2];

            if(sum==target){
                return new int[]{index1+1 , index2+1};
            }else if(sum<target){
                index1++;
            }else if(sum>target){
                index2--;
            }
        }
        return new int[]{-1,-1};
    }
    
}
