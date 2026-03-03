import java.util.*;

public class Main {
    public static void main(String[] args) {

        ProductRepository listProduct = new ProductRepository();


        listProduct.add(new ElectronicProduct("E01", "Laptop", 15000000, 24));
        listProduct.add(new ElectronicProduct("E02", "Điện thoại", 8000000, 12));
        listProduct.add(new FoodProduct("F01", "Bánh", 20000, 10));
        listProduct.add(new FoodProduct("F02", "Sữa", 30000, 5));


        System.out.println("===== DANH SÁCH SẢN PHẨM =====");
        for (Product p : listProduct.findAll()) {
            if (p != null) {
                p.displayInfo();
                System.out.println("Thành tiền: " + p.calculateFinalPrice());
                System.out.println("----------------------");
            }
        }

        System.out.println("===== TÌM SẢN PHẨM E01 =====");
        Product found = listProduct.findById("E01");
        if (found != null) {
            found.displayInfo();
            System.out.println("Thành tiền: " + found.calculateFinalPrice());
        } else {
            System.out.println("Không tìm thấy!");
        }


        System.out.println("===== SẮP XẾP THEO GIÁ TĂNG DẦN =====");
        List<Product> sortedList = new ArrayList<>(listProduct.findAll());

        Collections.sort(sortedList, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o1.getPrice(), o2.getPrice());
            }
        });

        for (Product p : sortedList) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
            System.out.println("----------------------");
        }


        System.out.println("===== THỐNG KÊ =====");
        Map<String, Integer> result = new HashMap<>();

        for (Product p : listProduct.findAll()) {
            if (p instanceof ElectronicProduct) {
                result.put("Electronic",
                        result.getOrDefault("Electronic", 0) + 1);
            } else if (p instanceof FoodProduct) {
                result.put("Food",
                        result.getOrDefault("Food", 0) + 1);
            }
        }

        System.out.println(result);
    }
}