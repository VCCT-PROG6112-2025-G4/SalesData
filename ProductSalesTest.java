/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.salesdata.SalesData;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test; 
import static org.junit.jupiter.api.Assertions.*; 

/**
 *
 * @author kiaan
 */
public class ProductSalesTest {
    
   
     // ProductSalesTest.java // JUnit 5 unit tests for ProductSales class. // To run these tests you need JUnit 5 on your classpath (e.g., using Maven/Gradle or adding junit-jupiter jars).
 
{      @Test     public void CalculateTotalSales_ReturnsTotalSales() {
 ProductSales ps = new ProductSales();  
 int[][] sample = {             {300,150,700},
 {250,200,600}         };        
 int expectedTotal = 300+150+700+250+200+600;
} // 2200
 assertEquals(expectedTotal, ps.totalSales(sample));     }   
@Test     public void
 AverageSales_ReturnsAverageProductSales() {      
     ProductSales ps = new ProductSales();
 int[][] sample = {             {300,150,700},             {250,200,600}         };         //
 Average of 6 numbers = 2200 / 6 = 366 (integer division)         assertEquals(366,
 ps.averageSales(sample));     } 

    @Test
    public void testMain() {
    }
   
    
    
    
    
    
}
