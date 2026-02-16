/**
 * Provides some methods for analyzing the remove method of the MyArrayList 
 * 
 * Use the debugger to see if there is a memory leak  
 * 
 * @author Marina Peregrino
 * @version October 2025 
 */

public class TestMyALDelete {
    /**
     * adds multiple elements to the list, then removes them from index 0 
     * each time fewer elements are added (and deleted).
     * 
     * Use the debugger to observe the contents of the unused portion of the array 
     * since all elements are removed, the array 
     */
    public static void test3(){
        MyArrayList<String> list = new MyArrayList<>();
        String s = "";
        
        
        for (int n =9; n >0; n--){
            for (int k = 0; k <n; k++){
                list.add(n+"");  
                s = list.toString(); 
            }
            System.out.println (list);
            s += "";
            for (int k = 0; k <n; k++){
                list.remove(0);  
                s = list.toString(); 
            }
            System.out.println (list);
        }
        // put a breakpoint here, observe the contents of list in the debugger
        System.out.println (list);
                
    } 
    
    public static void main (String [] args){
        test3();
        // Use the debugger and watch the private instance variable inside the list;
        // perhaps can MYAL can offer a test method 
        // to return a string of the Array contents (similar to toString)
        // but ignoring size 
    }
}
