package mk.ukim.finki.wp.lab.web;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.io.IOException;

@WebServlet(name = "DeleteDishFromChefServlet", urlPatterns = "/servlet/deleteDishFromChef")
public class DeleteDishFromChefServlet extends HttpServlet {

    private ChefService chefService;
    private DishService dishService;

    @Override
    public void init() throws ServletException {
        // Get the Spring context and inject the dependencies manually
        WebApplicationContext context =
                WebApplicationContextUtils.getWebApplicationContext(getServletContext());
        this.chefService = context.getBean(ChefService.class);
        this.dishService = context.getBean(DishService.class);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long chefId = Long.parseLong(req.getParameter("chefId"));
        String dishId = req.getParameter("dishId");

        Chef chef = chefService.findById(chefId);
        Dish dish = dishService.findByDishId(dishId);

        if (chef != null && dish != null) {
            // Remove the dish from the chef's list of dishes
            chef.getDishes().remove(dish);
            chefService.save(chef); // Save the updated chef object
        }

        // Redirect back to the chef details page after deletion
        resp.sendRedirect("/servlet/chefDetails?chefId=" + chefId);
    }
}
