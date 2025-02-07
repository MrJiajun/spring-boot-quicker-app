package kingdee.fm.strategy.implement;

import kingdee.fm.strategy.object.Cat;

public class ComparableSorter {

    /**
     * 选择排序
     * */
    public static void selectedSort(Comparable[] arr){
        for (int i = 0; i < arr.length; i++) {
            int minPox = i;
            for (int n = i + 1; n < arr.length; n++) {
                minPox = arr[n].compareTo(arr[minPox] ) == -1 ? n : minPox;
            }
            swap(arr, i, minPox);
        }
    }

    private static void swap(Comparable[] arr, int i, int n){
        Comparable tmp = arr[n];
        arr[n] = arr[i];
        arr[i] = tmp;
    }
}
