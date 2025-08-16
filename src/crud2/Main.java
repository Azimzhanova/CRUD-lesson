package crud2;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
       Product productService = new Product();

       //todo C - Create
        System.out.print("●●●●●●●●● CREATE ●●●●●●●●●");
        for (int i = 0; i < 3; i++) {
            Product proCreate = new Product();
            proCreate.setId(i + 1);

            System.out.print("\nWrite name product: ");
            proCreate.setName(sc.next());
            System.out.print("Write price: ");
            proCreate.setPrice(sc.nextInt());
            productService.createProduct(proCreate);
        }

        //todo R - Read
        System.out.println("\n●●●●●●● READ - get all ●●●●●●●");
        /// get ALL
        for (Product p : productService.getAllProducts()){
            if (p != null) {
                System.out.println(p);
            }
        }
        /// get BY ID
        System.out.println("\n●●●●●●●●● READ - get BY ID ●●●●●●●●●");
        System.out.print("Enter the get by id: ");
        System.out.println(productService.getByIdProduct(sc.nextInt()));


        //todo U - Update
        System.out.println("\n●●●●●●● UPDATE ●●●●●●●");
        System.out.print("Write id product is to update: ");
        long id = sc.nextLong();

        System.out.print("Write new name product: ");
        String newName = sc.next();

        System.out.print("Write price: ");
        int newPrice = sc.nextInt();

        Product newProduct = new Product();
        newProduct.setName(newName);
        newProduct.setPrice(newPrice);

        productService.updateProduct(id,newProduct);

        for (Product p : productService.getAllProducts()){
            if (p != null){
                System.out.println(p);
            }
        }

        //todo D - Delete
        System.out.println("\n●●●●●●●● DELETE ●●●●●●●●");
        System.out.print("Write product id to delete: ");
        long idDelete = sc.nextLong();

        productService.deleteProductById(idDelete);

        System.out.println("Now products: " + '\n');
        for (Product p : productService.getAllProducts()) {
            if (p != null){
                System.out.println(p);
            }
        }








    }
}
