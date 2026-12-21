/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author NUR DHIYA QISTINA 
 * Matric no: S79922
 */
import java.util.List;
import java.util.ArrayList;

public class SearchSortManager {
//---------------------------------------------------------  
// Sorting Algorithm 1 (Merge Sort by ISBN ascending)
//---------------------------------------------------------  
public void sortAlgorithmOne(List<Book> books){
    // check list is null or has 0/1 element so nothing needs sorting
    if(books == null || books.size() <= 1){
        return;
    }
    
    // split and merge into a new sorted list, then put it back
    List<Book> sorted = mergeSort(books); // builds and returns a NEW sorted list
    books.clear(); // wipes old contents of original list
    books.addAll(sorted); // copies sorted items back
}

// recursively divides into halves and merges them
private List<Book> mergeSort(List<Book> list){
    int n = list.size();
    if(n <= 1){
        return new ArrayList<>(list); // base case: copy single element
    }
    
    int mid = n/2;
    List<Book> left = mergeSort(list.subList(0,mid));
    List<Book> right = mergeSort(list.subList(mid,n));
    return merge(left,right);
}

// merges two ISBN-ascending lists while keeping stability
private List<Book> merge(List<Book> left, List<Book> right){
    List<Book> merged = new ArrayList<>(left.size() + right.size());
    int i=0; // pointer for left sublist
    int j = 0; // pointer for right sublist
    
    // pick smaller ISBN; <= keeps left items first
    while(i < left.size() && j < right.size()){
        String leftIsbn = left.get(i).getIsbn();
        String rightIsbn = right.get(j).getIsbn();
        if(leftIsbn.compareTo(rightIsbn) <= 0){
            merged.add(left.get(i++));
        }else{
            merged.add(right.get(j++));
        }
    }
    
    // append remaining elements
    while(i < left.size()){
        merged.add(left.get(i++));
    }
    while(j < right.size()) {
        merged.add(right.get(j++));
    }
    return merged;
}

//---------------------------------------------------------  
// Sorting Algorithm 2 (Quick Sort by ISBN ascending)
//---------------------------------------------------------  
public void sortAlgorithmTwo(List<Book> books){
    if(books == null || books.size()<= 1){
        return;
    }
    quickSort(books, 0, books.size()-1);
}

// recursively partitions and sorts both sides
private void quickSort(List<Book> books, int low, int high){
    if(low >= high){
        return; // base case
    }
    int pivotIndex = partition(books,low,high);
    quickSort(books, low, pivotIndex-1);
    quickSort(books, pivotIndex+1, high);
}

private int partition(List<Book> books, int low, int high){
    // median-of-three pivot so sorted/reverse lists are less likely to degrade
    int mid = low+(high-low)/2;
    if(books.get(mid).getIsbn().compareTo(books.get(low).getIsbn()) < 0){
        swap(books,low,mid);
    }
    if(books.get(high).getIsbn().compareTo(books.get(low).getIsbn()) < 0){
        swap(books,low,high);
    }
    if(books.get(high).getIsbn().compareTo(books.get(mid).getIsbn()) < 0){
        swap(books,mid,high);
    }
    swap(books,mid,high); // move pivot to end
    
    String pivot = books.get(high).getIsbn();
    int i = low-1; // boundary of elements <= pivot
    
    for(int j=low; j<high; j++){
        if(books.get(j).getIsbn().compareTo(pivot)<=0){
            i++;
            swap(books,i,j);
        }
    }
    swap(books,i+1,high); // put pivot in final sorted spot
    return i+1;
}

// swaps two elements in books when indices differ
private void swap(List<Book> books, int i, int j){
    if(i==j){
        return;
    }
    Book temp = books.get(i);
    books.set(i,books.get(j));
    books.set(j,temp);
}

//---------------------------------------------------------  
// Binary Search (PRECONDITION: list MUST be sorted by ISBN ascending)
//---------------------------------------------------------  
public Book binarySearchByIsbn(List<Book> sortedBooks, String targetIsbn){
    if(sortedBooks == null || sortedBooks.isEmpty() || targetIsbn == null){
        return null;
    }
    
    int low = 0;
    int high = sortedBooks.size()-1;
    
    while(low <= high){
        int mid = low+(high-low)/2; // avoids int overflow
        Book midBook = sortedBooks.get(mid);
        int cmp = midBook.getIsbn().compareTo(targetIsbn);
        
        if(cmp == 0){
            return midBook; // found
        }else if(cmp < 0){
            low = mid+1; // search right half
        }else{
            high = mid-1; // search left half
        }
    }
    return null; // not found
}

    List<Book> copyList(List<Book> list) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
