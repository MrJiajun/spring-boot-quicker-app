package kingdee.fm.designMode.strategy.catanddog.implement;

public class ComparatorSorter<T> {

    /**
     * 选择排序
     * */
    public void selectedSort(T[] arr, Comparator<T> comparator){
        for (int i = 0; i < arr.length; i++) {
            int minPox = i;
            for (int n = i + 1; n < arr.length; n++) {
                minPox = comparator.compare(arr[n], arr[minPox])== -1 ? n : minPox;
            }
            swap(arr, i, minPox);
        }
    }

    private void swap(T[] arr, int i, int n){
        T tmp = arr[n];
        arr[n] = arr[i];
        arr[i] = tmp;
    }
}
