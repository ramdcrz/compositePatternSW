package labSeatwork8;

import java.util.ArrayList;
import java.util.List;

public class MenuCategory implements MenuComponent {
    private String categoryName;
    private List<MenuComponent> menuComponents;

    public MenuCategory(String categoryName) {
        this.categoryName = categoryName;
        this.menuComponents = new ArrayList<>();
    }

    public void add(MenuComponent menuComponent) {
        menuComponents.add(menuComponent);
    }

    public void remove(MenuComponent menuComponent) {
        menuComponents.remove(menuComponent);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (MenuComponent component : menuComponents) {
            total += component.getPrice();
        }
        return total;
    }

    @Override
    public void print() {
        print(0);
    }

    private void print(int depth) {
        System.out.println("--- " + categoryName.toUpperCase() + " ---");
        if (depth == 0) {
            System.out.println();
        }
        for (MenuComponent component : menuComponents) {
            if (component instanceof MenuCategory) {
                ((MenuCategory) component).print(depth + 1);
            } else {
                component.print();
            }
        }
    }
}