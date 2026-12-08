package Task_1;
public class odd {
    public static void main(String[] args) {
        int arr[] = {2,1,5,4,8,7};
        int even = 0;
        int odd = 0;
        for (int i = 0; i < 10; i++) {
            if(arr[i]%2 == 0){
                even++;
            }
            else{
                odd++;
            } 
        }
        System.out.println("Count even:" +even);
        System.out.println("Count odd:" +odd);
    }
}
