class Cashier {
    int n;
    int discount;
    int curr;
    HashMap<Integer,Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        for(int i = 0; i < products.length; i++){
            map.put(products[i], prices[i]);
        }
        this.discount = discount;
        this.curr = 0;
    }
    
    public double getBill(int[] product, int[] amount) {
        double totalBill = 0.0;
        for(int i = 0; i < product.length; i++){
            totalBill += map.get(product[i]) * amount[i];
        }
        curr++;
        if(n == curr){
            // return totalBill;
            totalBill = totalBill * (double)((100.0 - discount) / 100);
            curr = 0;
        }
        return totalBill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */