package controller;

import service.CoffeeShopService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/coffeeshop/orders")
public class OrderController extends HttpServlet {
    private CoffeeShopService coffeeShopService;

    @Override
    public void init() throws ServletException {
        if (getServletContext().getAttribute("coffeeShopService") == null) {
            getServletContext().setAttribute("coffeeShopService", new CoffeeShopService());
        }
        this.coffeeShopService = (CoffeeShopService) getServletContext().getAttribute("coffeeShopService");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("orders", coffeeShopService.getOrders());
        request.getRequestDispatcher("/WEB-INF/views/orders.jsp").forward(request, response);
    }
}
