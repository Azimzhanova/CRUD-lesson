package crud2;

import crud1.Customer;

import java.util.Arrays;

public class Product {
    private long id;
    private String name;
    private int price;

    public Product() {
    }

    ;

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    //todo DATABASE
    Product[] products = new Product[5];
    int count = 0;

    //todo C - Create
    public void createProduct(Product p){
        if (count < products.length){
            products[count++] = p;
            System.out.println("Success!");
        }else {
            System.out.println("STOP!");
        }
    }

    //todo R - Read
    /// get ALL
    public Product[] getAllProducts(){
        return products;
    }

    /// get BY ID
    public Product getByIdProduct(long id){
        for (Product p : products){
            if (p.getId() == id){
                return p;
            }
        }
        return null;
    }


    //todo U - Update
    public void updateProduct(long id, Product newProduct) {
        boolean found = false;

        for (Product p : products){
            if (p != null && p.getId() == id){
                p.setName(newProduct.getName());
                p.setPrice(newProduct.getPrice());

                found = true;
                System.out.println("Success! " + '\n');
                }
            }
        if (!found){
            System.out.println("Product with id " + id + " not fount!");
        }
    }


    //todo D - Delete
    public void deleteProductById(long id){
        int index = -1;

        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getId() == id){
                index = i;
                break;
            }
        }
        if (index == -1){
            System.out.println("Product with id " + id + " not found!");
            return;
        }

        Product[] newProducts = new Product[products.length - 1];

        // ДО index
        for (int i = 0; i < index; i++) {
            newProducts[i] = products[i];
        }

        // ПОСЛЕ index
        for (int i = index; i < newProducts.length; i++) {
            newProducts[i] = products[i + 1];
        }

        products = newProducts;
        System.out.println("Product with id " + id + " deleted!");
    }














    @Override
    public String toString() {
        return  "Id: " + id + "\n" +
                "Name: " + name + '\n' +
                "Price: " + price + "\n";
    }
}
