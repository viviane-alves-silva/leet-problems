package br.edu.ufcg;

public class BinarySearch {
    
    public int BinarySearch(int[] array, int x){
        if(array.length == 0 || array == null){
            //nao faz nada
        }

        return search(array, 0, array.length - 1, x);
    }

    private int search(int[] array, int leftIndex, int rightIndex, int x){
        int mid = leftIndex + (rightIndex - leftIndex)/2;
        int result;

        if(leftIndex > rightIndex){
            result = -1;
        }

        else if(x == array[mid]){
            result = mid;
        }

        else if(x < array[mid]){
            result = search(array, leftIndex, mid - 1, x);
        }

        else {
            result = search(array, mid + 1, rightIndex, x);
        }

        return result;
    }

}
