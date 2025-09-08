                       /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cos2208;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author nongw
 */
public class LAB8 {
    public static void main(String[] args) throws IOException  {
        int hourI, hourO;
        int minI, minO;
        int totalmin, tth = 0, ttm = 0;
        double parkfee = 0;
        String[] a;
        a = new String[4];
        BufferedReader in = new BufferedReader (new InputStreamReader(System.in));
        System.out.println("----------------Time in----------------" );
        System.out.print("hour : " );
        a[0] = in.readLine();
        System.out.print("min : " );
        a[1] = in.readLine();
        System.out.println("----------------Time out----------------");
        System.out.print("hour : " );
        a[2] = in.readLine();
        System.out.print("min : " );
        a[3] = in.readLine();
        hourI = Integer.parseInt(a[0]);
        minI = Integer.parseInt(a[1]);
        hourO = Integer.parseInt(a[2]);
        minO = Integer.parseInt(a[3]);
        
        if ((hourI <= 4 && hourI >=20) || (hourO <= 4 && hourO >=20)) {
            System.out.println("Error");
            return;
        }
        else if ((hourI < 0) || (hourO < 0 )) {
            System.out.println("Error");
            return;
        }
        if(minI > 60 || minO > 60) {
            System.out.println("Error");
            return;
        }
        else if ((minI < 0) || (minO < 0 )) {
            System.out.println("Error");
            return;
        }
        if (hourI > hourO) {
             System.out.println("Error");
            return;
        }
        if(minI==0 && minO==0) {
            ttm = 0;
            tth = hourO - hourI;
        }
        else if (minI!=0 && minO==0) {
            ttm = 60-minI;
            tth = ((hourO-1)-hourI);
        }
        else if (minI==0 && minO!=0) {
            ttm = minO;
            tth = (hourO-hourI);
        }
        else if (minI!=0 && minO!=0) {
            if (minI > minO) {
                ttm = (minO+60)-minI;
                if ((hourO-1)==hourI) {
                    tth = 0;
                }
                else if ((hourO-1)>hourI) {
                    tth = ((hourO-1)-hourI);
                }
            }
            else if (minI < minO) {
                ttm = (minO - minI);
                tth = (hourO - hourI);
            }
             else if (minI == minO) {
                ttm = 0;
                tth = (hourO - hourI);
            }
        }
        totalmin = (tth * 60) + ttm;
                
        if (totalmin <= 30) {
            parkfee = 0.00;
        }
        else if (totalmin >= 31 && totalmin <= 120) {
            parkfee = (totalmin - 30) * 1.00;
        }
        else if (totalmin >= 121 && totalmin <= 240) {
            parkfee = (90 * 1.0) + ((totalmin - 120) * 1.50);
        }
        else if(totalmin > 240) {
            parkfee = (90 * 1.0) + (120 * 1.5) + ((totalmin - 240) * 2.00);
        }
        
        System.out.println("----------------------------------------------");
        System.out.println("minute : "+totalmin);
        System.out.println("Parking fee : "+parkfee);
    }
    
}
