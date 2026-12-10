package level_1;

import java.util.ArrayList;

public class Sale {

    private ArrayList<Product> products;
    private double totalPrice;

    public Sale(){
        this.products = new ArrayList<>();
        this.totalPrice = 0;
    }

    public double calculateTotal() throws EmpySaleException{

        if(this.products.isEmpty()){
            throw new EmpySaleException();
        }

        return products.stream().mapToDouble(Product::getPrice).sum();

    }

    public void addProduct(Product product){
        this.products.add(product);
    }

    public Product selectProduct(int index){

        if (index < 0 || index >= this.products.size()){
            throw new IndexOutOfBoundsException("The index is completely out of range");
        }

        return products.get(index);
    }
}
