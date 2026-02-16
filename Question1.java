public class Question1{

    public static void findMinMax(int[] numbers){

        if(numbers == null || numbers.length == 0){
            System.out.println("Error: Invalid Array");
            return;
        }

        int min = numbers[0];
        int max = numbers[0];

        for(int i = 1; i < numbers.length; i++){

            if(numbers[i] < min){
                min = numbers[i];
            }

            if(numbers[i] > max){
                max = numbers[i];
            }

        }

        System.out.println("Min: " + min + ", Max: " + max);
    }

    public static void main(String[] args){

        int[] arr1 = {7,2,9,1,5};
        findMinMax(arr1);

        int[] arr2 = {-10,0,50,-2};
        findMinMax(arr2);

        int[] arr3 = {5,5,5,5};
        findMinMax(arr3);

        int[] arr4 = {};
        findMinMax(arr4);

    }

}
