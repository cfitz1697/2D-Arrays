public class Arrays2D {

    public static void main(String[] args) {
        
        /*One dimensional array
        int[] oneDarray = {11, 22, 33};
        Two dimensional array*/
        
        int[][] array = {{22, 13, 17},
                         {55, 18, 20},
                         {14, 100, 23},
                         {55, 77, 88}
                         };
                
        
        
        
        String[][] rect = {{"-", "-", "-", "-", "-"},    
                          {"-", "-", "-", "-", "-"},
                          {"-", "-", "-", "-", "-"}
        };
        
        
        //Outer loop
        for(int i=0; i<array.length; i++) {
            //Inner loop
            //This rule says: in one loop of outer loop we need to wait all the loops for 
            //the inner loop,
            //when i=0 (outer loop): we need to wait for the inner loop to run for j=0,
            //j=1, j=2 before we go back to the outer loop for it's next loop    
            for(int j=0; j<array[i].length; j++) {
                System.out.print("(i=" +i+" ,j="+j+")="+array[i][j]);
                System.out.println();
            }
        }
        
        // Calculate the average of the array
        int sum = 0;
        int count = 0;
        
        for(int i=0; i<array.length; i++) {
            for(int j=0; j<array[i].length; j++) {
                sum += array[i][j];
                count++;
            }
        }
        
        double average = (double)sum / count;
        System.out.println("\nSum: " + sum);
        System.out.println("Total #: " + count);
        System.out.printf("Avg: %.2f ", average);
    }
}