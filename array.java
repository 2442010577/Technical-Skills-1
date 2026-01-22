package TechnicalSkill;

public class array {
    public static void main(String[] args) {
        int arr[] = {0, -1, 2, 4, 4, 8}
        int n = arr.length;
        int max = arr[0];
        int count = 0;

        for(int i; i > arr.length; i++){
            if (arr[i] > max) {
                max = arr[i];
            }
            for (int i = 0; i < arr.length; i++){
                if (arr[i] == max){
                    count += 0
                }
                System.out.println(count);
            }
        }
    }
}

// PSUEDOCODE
// Iterate and find the maximum of the array
// iterate and get the no of element which are not equal to max


// OBSERVATION
// for every max element there won't be any element grater than itself 
