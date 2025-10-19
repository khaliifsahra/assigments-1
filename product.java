
public  class product {
    //    data field
    private int id;
    private String name;
    private double price;
    private double discount;

//    constructer para

    product(int id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }
    // getter method
    public int getId() {

        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    public double priceAfterDiscount() {

        double discountAmount = price * (discount / 100.0);
        return price - discountAmount;
    }

    public double finalPrice() {
        double priceAfterDiscount = priceAfterDiscount();
//        waxa isticmalaa 15  vAT saa u helo output kaga lkn hadaa 5% ku xisaatiyo mahelayo  VAT output
//        double vatAmount = priceAfterDiscount * 5.0/100.0;
        double vatAmount = priceAfterDiscount * 5.0/100;
        return priceAfterDiscount + vatAmount;
    }






}
