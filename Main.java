
public class Main {

// arrays = searching an array


    public static void main(String[] args){


        int[] numbers = {1, 2, 3, 6, 9, 11, 23};
        String[] fruits = {"Apple", "Orange", "banana"};
        String  target = "pineapple";
        boolean isFound = false;

        for(int i = 0; i < fruits.length; i++){

            if (fruits[i].equals(target)) {

                System.out.println("Element found at index " + i);
                isFound = true;
                break;
            }

        }

        if(!isFound){

            System.out.println("element not found in the array");

        }
    }
}
