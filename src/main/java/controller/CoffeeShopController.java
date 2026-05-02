package controller;

import service.CoffeeShopService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/coffeeshop")
public class CoffeeShopController extends HttpServlet {
    private CoffeeShopService coffeeShopService;

    @Override
    public void init() throws ServletException {
        // Initialize the service and store it in ServletContext to share it among servlets
        if (getServletContext().getAttribute("coffeeShopService") == null) {
            getServletContext().setAttribute("coffeeShopService", new CoffeeShopService());
        }
        this.coffeeShopService = (CoffeeShopService) getServletContext().getAttribute("coffeeShopService");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("coffees", coffeeShopService.getCoffees());
        request.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String coffeeType = request.getParameter("coffeeType");
        if (coffeeType != null && !coffeeType.trim().isEmpty()) {
            coffeeShopService.placeOrder(coffeeType);
        }
        // Redirect to orders page to avoid re-submission on refresh
        response.sendRedirect(request.getContextPath() + "/coffeeshop/orders");
    }
}
