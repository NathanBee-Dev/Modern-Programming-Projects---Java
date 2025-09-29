public class Question44Class {

    //Does most of the work, validates input and calls the other methods.
    public Object averageSubArray(final int[] inputArray, int start, int end) {
        if (start > end || start < 0 || end > inputArray.length)
            throw new IllegalArgumentException("The given indexes are invalid.");
        int[] sublist = subListMaker(inputArray, start, end);

        slowSortArray(sublist, 0, sublist.length);

        return getAverage(sublist);
    }


    //Gets the average of the sublist, aside from the second lowest element
    private double getAverage( final int[] sublist) {
        double total = 0.0;
        double average;
        double length = sublist.length;

        total+= sublist[0];
        length-=1;
        for (int i = 2; i < sublist.length; i++) {
            total+= sublist[i];
        }
        average = total/length;

        return average;
    }

    //This method cuts the list into a sublist, which is what is then checked elsewhere
    private int[] subListMaker(final int[] inputArray, int start, int end) {
        int[] tempList = new int[end-start];
        int cutter = start;
        for( int i = 0; i < tempList.length; ++i ){
            tempList[i]= inputArray[cutter++];
        }
        return tempList;
    }


    void slowSortArray(int[] List, int startPoint, int length){
        for (int i = startPoint; i < length - 1; i++) {
            if (List[i] > List[i + 1]) {

                // Swapping left and right using swap var
                int swap = List[i];  //swap becomes left
                List[i] = List[i + 1]; //left becomes right
                List[i + 1] = swap; // right becomes left (swap)
                --i;
            }
        }

    }

}
