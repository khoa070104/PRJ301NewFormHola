/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;


public class ExecuteController extends HttpServlet {

    
    

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
    }
    
    private boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String aStr = request.getParameter("a");
        String bStr = request.getParameter("b");
        PrintWriter pw = response.getWriter();
        
        int a = 0;
        int b = 0;
        
        
        try {
            a = Integer.parseInt(aStr);
            b = Integer.parseInt(bStr);
            
            if(a > b){
               pw.append("<div id=\"txtError\">You must input a<=b</div>");
            } else {
                String primes = ""; // 2,3
                boolean first = true;
                for (int i = a; i <= b; i++) {
                    if(isPrime(i)){
                        if(!first){
                            primes += ",";
                        }
                        primes += i;
                        first = false;
                    }
                }
                pw.append("<div id=\"txtOutput\">"+primes+"</div>");
            }
        } catch (Exception e) {
        }
    }


}
