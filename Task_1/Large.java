package Task_1;
public class Large {
    public static void main(String[] args) {
        int arr[] = {10,40,50,60,30};
        int max = arr[0];
        for (int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        
        System.out.println("Largest element:" +max);
    
    }
    
}
