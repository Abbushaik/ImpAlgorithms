import java.util.*;

class Main {
	
	static int partition(int arr[],int l,int h)
	{
		int pivot = arr[l];
		int i=l,j=h;
		do
		{
			do
			{
				i++;
			}while(i<=h && arr[i]<=pivot);
			do
			{
				j--;
			}while(j>=l && arr[j]>pivot);
			if(i<j)
			{
				int temp = arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
		}while(i<j);
		
		int temp = arr[l];
		arr[l]=arr[j];
		arr[j]=temp;
		return j;
	}
	static void QuickSort(int arr[],int l,int h)
	{
		if(l<h)
		{
			int j = partition(arr,l,h);
			QuickSort(arr,l,j);
			QuickSort(arr,j+1,h);
		}
	}
	static void merge(int arr[],int l,int m,int h)
	{
		int i = l,j = m+1;
		List<Integer> dum = new ArrayList<>();
		while(i<=m && j<=h)
		{
			if(arr[i]<=arr[j])
			{
				dum.add(arr[i++]);
			}
			else
			{
				dum.add(arr[j++]);
			}
		}
		while(i<=m)
		{
			dum.add(arr[i++]);
		}
		while(j<=h)
		{
			dum.add(arr[j++]);
		}
		
		for(int r=l,p=0;r<=h;r++,p++)
		arr[r]=dum.get(p);
	}
	static void mergeSort(int arr[] ,int l,int h)
	{
		if(l<h)
		{
			int m = (l+h)/2;
			mergeSort(arr,l,m);
			mergeSort(arr,m+1,h);
			merge(arr,l,m,h);
		}
	}
    public static void helper(Scanner sc) 
    {
        int n = sc.nextInt();

        int arr[] = new int[n+1];

        for (int i = 0; i < n; ++i)
            arr[i] = sc.nextInt();
            
        arr[n]=Integer.MAX_VALUE;
		
		System.out.println("Before Sorting...");
		for(int i=0;i<n;i++)
		System.out.print(arr[i]+" ");
		//mergeSort(arr,0,n-1);
		QuickSort(arr,0,n);
		System.out.println();
		System.out.println("After Sorting..");
		
		
		for(int i=0;i<n;i++)
			System.out.print(arr[i]+" ");

    	
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            helper(sc);
        }
    }
}