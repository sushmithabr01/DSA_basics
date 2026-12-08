package Task_1;
public class search {
    public static void main(String[] args) {
        int arr[] = {10,30,40,50,20};
        int key = 40;
        int found = -1;

        for(int i = 0;i<arr.length;i++){
                if (arr[i] == key) {
                found = i;
                break;
            }
            }
            if(found != -1){
                System.out.println("the key element is found:" +key);
            }
            else {
                System.out.println("the key not found:" +found);
        }
    }
}
