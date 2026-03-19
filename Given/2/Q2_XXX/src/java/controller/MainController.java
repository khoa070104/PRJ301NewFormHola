/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.Result;


@WebServlet(name="MainController", urlPatterns={"/main"})
public class MainController extends HttpServlet {

    
    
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
        
        HttpSession session = request.getSession();// Tạo Session
        
        List<Result> resList = (List<Result>) session.getAttribute("resList");
        if (resList == null) {
            resList = new ArrayList<>();
        }
        
        try {
            int a = Integer.parseInt(aStr.trim());
            int b = Integer.parseInt(bStr.trim());
            
            for (Result result : resList) {
                if(result.getA() == a && result.getB() == b){
                    request.setAttribute("msgError", "Execution existed!");
                    request.getRequestDispatcher("MyExam.jsp").forward(request, response);
                    return;
                }
            } 
            
            int sum = 0;
            for (int i = a; i <= b; i++) {
                if(isPrime(i)){
                    sum += i;
                }
            }
            resList.add (  new Result(a, b, sum) );
            request.setAttribute("res", sum);
            session.setAttribute("resList", resList);
            request.getRequestDispatcher("MyExam.jsp").forward(request, response);
        } catch (Exception e) {
        }
        
    }


}
