package level_1;

public class Main {

    public static void main(String[] args) throws EmpySaleException {

        Product product1 = new Product("Banana", 1);
        Product product2 = new Product("Apple", 1.5);

        Sale sale = new Sale();

        sale.addProduct(product1);
        sale.addProduct(product2);

        System.out.println(sale.calculateTotal());

        Sale sale2 = new Sale();

/*        System.out.println(sale2.calculateTotal());*/

        selectProduct(sale, 4);

    }

    public static void selectProduct(Sale sale, int index){

        try{
            sale.selectProduct(3);

        }catch(IndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}
