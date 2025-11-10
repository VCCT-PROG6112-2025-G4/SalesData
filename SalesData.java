/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.salesdata;

/**
 *
 * @author kiaan
 */
public class SalesData {

    public static void main(String[] args) {
    // ProductSales.java // Helper class that provides calculations for product sales. // This
 //class is separate from the UI to make it easier to test. 
 public class SalesData {      
// Return total sum of all sales   
         public int totalSales(int[][] data) 
         {         if (data ==
 null) return 0; 
         int sum = 0;         for (int[] row : data) {             if (row ==
 null) continue;             for (int val : row) sum += val;         }         return sum;     }
 // Return average sales (integer average)     // This averages across all data points (products * years)   
 public int averageSales(int[][] data) {         if (data == null) return 0;
 int sum = 0;         int count = 0;         for (int[] row : data) {             if (row ==
 null) continue;             for (int val : row) {                 sum += val;
 count++;             }         }         return (count == 0) ? 0 : (sum / count);     }      
 //Count number of individual product entries strictly over the given limit  
         public int
 countOverLimit(int[][] data, int limit) {         if (data == null) return 0;         int count
 = 0;         for (int[] row : data) {             if (row == null) continue;             for
 (int val : row) {                 if (val > limit) count++;             }         }
 return count;     }      // Count number of individual product entries strictly under the given limit    
         public int countUnderLimit(int[][] data, int limit) {         if (data == null)
 return 0;         int count = 0;         for (int[] row : data) {             if (row == null)
 continue;             for (int val : row) {                 if (val < limit) count++;
 }         }         return count;     } }   
        
        
        
        
        
        
        
        
        
        
    }
}
