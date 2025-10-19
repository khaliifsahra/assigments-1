public class productMain {
    public static void main(String[] args) {
        // Create two products
        product p1 = new product(1, "Laptop", 500.0, 10.0);
        product p2 = new product(2, "Phone", 300.0, 5.0);
        product p3 = new product(3, "ipad", 700.0, 2.0);

        // calculations
        cal(p1);
        cal(p2);
        cal(p3);
    }
    public static void  cal(product products){
        double  oroginal= products.getPrice();
        double afterDiscount=products.priceAfterDiscount();
        double finalWithVAT=products.finalPrice();

        System.out.println(products.getName() + " original : " + oroginal + " after discount: " + afterDiscount + " final with VAT: " + finalWithVAT);
    }
}
