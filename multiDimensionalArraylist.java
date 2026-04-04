//multi-dimensional ArrayLIst
//list that contains multipal array list
// mainlist = list1 = 1,2 || list2 = 3,4
//declairation : Arraylist<Arraylist<Intager>> mainlist = new Arraylist<>();
//means list in list....

import java.util.*;

public class multiDimensionalArraylist{
    public static void main(String args[]){
        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        
        list1.add(1); list1.add(2);
        mainlist.add(list1); // add list1 in mainlist
        
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(3); list2.add(4);
        mainlist.add(list2); //add list2 in mainlist
        
        //now there is 2 list present in mainlist : list1, list2
        //for loop for geting stored list in mainlist...
        
        for(int i=0; i < mainlist.size(); i++){
            //currentList list for store lists in mainlist
            //it store list1, list2 in mainlist....
            ArrayList<Integer> currentList = mainlist.get(i);
            
            //now for geting data in list1, and list2 
            //this for  print data stored in lists list1 = 1,2  list2=3,4
            for(int j=0; j<currentList.size(); j++){
                System.out.print(currentList.get(j) + " ");
            }
            System.out.println();
            
        }
        
        System.out.println(mainlist);
            
    }
        
    
}
