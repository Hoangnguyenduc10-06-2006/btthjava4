public class FoodProduct extends Product{
    int discountPercent ;

    public FoodProduct(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }
    @Override
    public double calculateFinalPrice(){
        return price - (price * discountPercent / 100);
    };

    @Override
    public void displayInfo() {
        System.out.println("====thông tin====");
        System.out.println("mã: "+ id +" | tên: "+name +" | giá gốc: "+ price +"phần trăm giảm giá: "+ discountPercent);
    }

}
