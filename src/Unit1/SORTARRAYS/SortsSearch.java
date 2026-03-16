package SORTARRAYS;

public class SortsSearch {
	//iterative linear search
	
	public static void displayArray(int[] array) {
		String s="[";
		for (int i : array)
			s+=i + ", ";
		System.out.println(s.substring(0, s.length()-2)+ "]");
	}
	

	public static int linearSearchRecursive(int[] a, int lookFor)

	{
		return linearSearchRecursive(a, lookFor, 0);
	}

	private static int linearSearchRecursive(int[] a, int lookFor, int index) {
		//Fill in
		return 0;
	}
	
	
	
	/**
	 * Recursively finds the index number of lookFor in an array using Binary Search
	 * 
	 * @param arr. arr must be ordered for the algorithm to work
	 * @return the index number of lookFor. -1 if not found
	 */

	public static int binarySearch(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;
		int mid = arr.length / 2;
		while(right > left) {
			if(arr[mid] == target)
				return mid;
			else if(target > arr[mid]) {
				left = mid + 1;
				mid = (left + right) / 2;
			}
			else
				right = mid - 1;
				mid = (left + right) / 2;
			}
	return -1;
			

	}
	
	public static int binarySearchRecursive(int[] arr, int lookFor) {
		return binarySearchRecursive(arr, lookFor, 0, arr.length - 1);
	}

	static int binarySearchRecursive(int arr[], int lookFor, int start, int end) {
		//Fill in 




		
		return -1;

	}

	

	public static void selectionSort(int[] array) {
		
		
		int min, temp, index;
		
		for(int i = 0; i<array.length; i++) {
			min = array[i];
			index=i;
			for(int j = i+1; j<array.length; j++) {
				if(array[j] < min) {
					min = array[j];
					index = j;
				}
			}
			temp = array[i];
			array[i] = min;
			array[index] = temp;
			System.out.print(i+1 + ") ");
			for(int k = 0; k<array.length; k++) {
				System.out.print(array[k] + " ");
			}
			System.out.println();
		}
		
	}

	public static void selectionSortRecursive(int[] array) {
		selectionSortRecursive(array, 0);
	}

	public static void selectionSortRecursive(int[] array, int startIndex) {
		//Fill in
	}

	public static void insertionSort(int[] array)
    {
		for (int outer = 1; outer < array.length; outer++)
		{
			int position = outer;
			int key = array[position];
    // Shift larger values to the right
			while (position > 0 && array[position - 1] > key)
			{
				array[position] = array[position - 1];
				position--;
			}

			array[position] = key;
		}
    }

	static void insertionSortRecursive(int array[]) {
	       insertionSortRecursive( array, array.length);
	}
	
	static void insertionSortRecursive(int array[], int index){
		//Fill in
	}	
	public static void merge(int arr[], int l, int m, int r)
    {
        // Find sizes of two subarrays to be merged
        int n1 = m - l + 1;
        int n2 = r - m;
 
        // Create temp arrays
        int L[] = new int[n1];
        int R[] = new int[n2];
 
        // Copy data to temp arrays
        for (int i = 0; i < n1; ++i)
            L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[m + 1 + j];
 
        // Merge the temp arrays
 
        // Initial indices of first and second subarrays
        int i = 0, j = 0;
 
        // Initial index of merged subarray array
        int k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            }
            else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
 
        // Copy remaining elements of L[] if any
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
 
        // Copy remaining elements of R[] if any
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
	
	static public void mergeSortRecursive(int[] array) {
		mergeSortRecursive(array, 0, array.length-1);
	}

	static public void mergeSortRecursive(int[] array, int left, int right) {
		int mid;
		if (right > left) {
			mid = (right + left) / 2;
		    mergeSortRecursive(array, left, mid);
		    mergeSortRecursive(array, (mid + 1), right);
		    merge(array, left, mid, right);
		}
	}
	
	public static void quickSort (int[] list) {
       quickSort(list,0, list.length-1);
	}

    public static void quickSort (int[] list, int first, int last)
    {
    	int g = first, h = last;
    	//int midIndex = (first + last) / 2;
    	//int dividingValue = list[midIndex];
    	int pivot = list[first];
    	do
    	{ 
    		while (list[g] < pivot)
    			g++;
    		while (list[h] > pivot)
    			h--;
    		if (g <= h)
    		{
    		//swap(list[g], list[h]);
    			int temp = list[g];
    			list[g] = list[h];
    			list[h] = temp;
    			g++;
    			h--;
    		}
    	} while (g < h);
    	if (h > first)
    		quickSort (list,first,h);
    	if (g < last)
    		quickSort (list,g,last);
    }
	

	public static void main(String[] args) {
		int[] x = { 11, 2, 3, 36, 17 };
		selectionSort(x);
		//selectionSortRecursive(x);
		//insertionSort(x);
		//insertionSortRecursive(x);
		//mergeSortRecursive(x);
		//displayArray(x);
		
		 //System.out.println("linear Search: " +linearSearch(x,11));
		// System.out.println("linear Search: " +linearSearch(x,17));
		// System.out.println("linear Search: " +linearSearch(x,56));
		// System.out.println("linear Search: " +linearSearch(x, 36));
		// System.out.println("linear Search: " +linearSearchRecursive(x,11));
		// System.out.println("linear Search: " +linearSearchRecursive(x,17));
		// System.out.println("linear Search: " +linearSearchRecursive(x,56));
		// System.out.println("linear Search: " +linearSearchRecursive(x, 36));
		 //System.out.println("Binary Search: " +binarySearch(x,11));
		// System.out.println("Binary Search: " +binarySearch(x,17));
		// System.out.println("Binary Search: " +binarySearch(x,-56));
		// System.out.println("Binary Search: " +binarySearch(x, 36));
		// System.out.println("Binary Search: " +binarySearchRecursive(x,11));
		// System.out.println("Binary Search: " +binarySearchRecursive(x,17));
		// System.out.println("Binary Search: " +binarySearchRecursive(x,-56));
		// System.out.println("Binary Search: " +binarySearchRecursive(x, 36));
		/**
		 * ArrayList<Integer> numb = new ArrayList<Integer>(); numb.add(6); numb.add(3);
		 * 
		 */	
	

}
}