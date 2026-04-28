public class Experiment {

    private Sorter sorter = new Sorter();
    private Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type){
        long start = System.nanoTime();

        if(type.equals("basic")){
            sorter.basicSort(arr);
        }else{
            sorter.advancedSort(arr);
        }

        long end = System.nanoTime();
        return end - start;
    }

    public long measureSearchTime(int[] arr, int target){
        long start = System.nanoTime();
        searcher.search(arr, target);
        long end = System.nanoTime();

        return end - start;
    }

    public void runAllExperiments(){
        int[] sizes = {10, 100, 1000};
        for(int size :sizes){
            System.out.println("\nArray size: " + size);

            int[] arr = sorter.randomArrGener(size);

            int[] arr1  = arr.clone();
            int[] arr2 = arr.clone();
            long basicTime = measureSortTime(arr1, "basic");
            long advancedTime = measureSortTime(arr2, "advanced");

            sorter.advancedSort(arr2);
            long searchTime = measureSearchTime(arr2, arr2[size/2]);

            System.out.println("Bubble sort time: " + basicTime);
            System.out.println("Quick sort time: "+ advancedTime);
            System.out.println("Binary search time: "+ searchTime);
        }
    }
}
