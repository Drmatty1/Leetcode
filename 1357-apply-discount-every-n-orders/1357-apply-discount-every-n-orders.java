class Cashier {
    int []prices;
    int n ;
    int discount;
    int count ;
    int []invProd;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = prices;
        count = 0;
        invProd = new int[201];
        for(int i=0; i<products.length; i++) 
            invProd[products[i]] = prices[i];
    }
    
    public double getBill(int[] product, int[] amount) {
        count ++;
        double bill = 0;
        for(int i=0; i<product.length; i++){
            bill += 1D*amount[i]*(invProd[product[i]]);
        }
        if(count%n == 0){
            bill = bill*(100-discount)/100;
        }
        return bill;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */