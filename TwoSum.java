/* import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] num = {3, 2, 4};
        int target = 6;

        int[] result = solve(num, target);
        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }

    public static int[] solve(int[] num, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < num.length; i++) {
            int complement = target - num[i];
            Integer index = seen.get(complement);

            if (index != null) {
                return new int[]{index, i};
            }

            seen.put(num[i], i);
        }

        return new int[]{-1, -1};
    }
} */


//time complexity=n^2
//brute Force Solution
/* public class TwoSum{
        public static void main(String[] args) {
            int arr[]={5,2,11,7,15};
            int target=9;
            solution(arr,target);
        }
        public static void solution(int arr[],int target){
               for(int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    int newnum=arr[i]+arr[j];
                    if(newnum==target){
                        System.out.println("found at ["+i+","+j+"]");
                    }
                  
                }
               }

        }
    }
 */



    //better approach
    //time complexity=nlogn why??--
    //cause we use sorting so sorting time complexity is=O(nlogn)
    //and while loop complexity is O(n)
    //so if array will already sorted then time compelixty will be O(n)

   /*  import java.util.Arrays;
    public class TwoSum{
        public static void main(String arg[]){
         int arr[]={2,5,7,11,15};
         int target=9;
         Arrays.sort(arr);
         int arr2[]=solution(arr,target);
         for(int value:arr2){
            System.out.print(value);
         }
        }

        public static int[] solution(int arr[],int target){

            int str=0;
            int end=(arr.length)-1;
            while(str<end){
                int sum=arr[str]+arr[end];
                if(sum==target){
                    return new int[]{str,end};
                }else if(sum<target){
                    str++;
                    sum=arr[str]+arr[end];
                }else{
                    end--;
                    sum=arr[str]+arr[end];
                }

            }
            return new int[]{-1, -1};
        }
    }
 */



    