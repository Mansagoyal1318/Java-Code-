import java.util.*;

//mainlist : list1=1,2,3,4,5; list2=2,4,6,8,10; list3=3,6,9,12,15;

public class MultiArraylistStore {
	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();
		ArrayList<Integer> list1 = new ArrayList<>();
		ArrayList<Integer> list2 = new ArrayList<>();
		ArrayList<Integer> list3 = new ArrayList<>();

		for(int i=1; i<=5; i++) {
			list1.add(i*1);
			list2.add(i*2);
			list3.add(i*3);
		}

		
		mainlist.add(list1);
		mainlist.add(list2);
		mainlist.add(list3);
		//first run all code withour this remove method then add this 2 line for remove
		//now we can remove data from a perticular index in list...
		list1.remove(3);
		list2.remove(2);
		
		//this print lists....
		System.out.println(mainlist);

		//loop for print data in lists...
		for(int i=0; i< mainlist.size(); i++) {
			ArrayList<Integer> currentList = mainlist.get(i);
			for(int j=0; j<currentList.size(); j++) {
				System.out.print(currentList.get(j) + " ");
			}
			System.out.println();
		}
		
		
		
		
	}
}



