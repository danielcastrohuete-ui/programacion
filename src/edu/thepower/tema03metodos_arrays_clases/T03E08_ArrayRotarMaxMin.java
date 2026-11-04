package edu.thepower.tema03metodos_arrays_clases;

public class T03E08_ArrayRotarMaxMin {
    public static void main(String[] args) {
        int[] nums = {4, -1, 2, 10, 8, -1, 3, 4, 9, 1};
        int max = 0;
        int min = 0;
        int aux;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] >= nums[max]){
                max = i;
            }
            if (nums[i] <= nums[min]){
                min = i;
            }
        }
        aux = nums[max];
        nums[max] = nums[min];
        nums[min] = aux;
        for (int n: nums){
            System.out.print(n + " ");
        }
    }
}