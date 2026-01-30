package service;

import dao.FoodItemDAO;
import dto.FoodItem;

import java.util.List;

public class FoodItemService {
    private FoodItemDAO dao = new FoodItemDAO();

    public boolean addFoodItem(String name, double price, boolean available) {
        FoodItem item = new FoodItem(name, price, available);
        return dao.addFoodItem(item);
    }

    public boolean updateFoodItem(int id, double price, boolean available) {
        FoodItem item = dao.getItemById(id);
        if (item != null) {
            item.setPrice(price);
            item.setAvailable(available);
            return dao.updateFoodItem(item);
        }
        return false;
    }

    public void viewAllItems() {
        List<FoodItem> items = dao.getAllItems();
        System.out.println("ID\tName\tPrice\tAvailable");
        for (FoodItem item : items) {
            System.out.println(item);
        }
    }
}
