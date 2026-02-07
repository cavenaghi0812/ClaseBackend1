package costumersystem;

import java.util.Scanner;

public class SellingSystem {

    static  Scanner input = new Scanner(System.in);


    //atributos del producto

    static int id;
    static String name;
    static Double price;
    static int quantity;
    static boolean state;

    //llamar funciones
    public static void main(String[] args) {
        createProducts();
        getProducts();
        System.out.println("Ingrese el id del producto a actualizar");

        int id = input.nextInt();
        input.nextLine();
        updateProducts(id);

        System.out.println("Ingrese el id del producto a eliminar");
        int deleteid = input.nextInt();
        input.nextLine();
        deleteProducts(id);
    }

    // metodos de la clase
    public static void createProducts(){
        System.out.println("Ingrese el id del producto");
        id = input.nextInt();
        input.nextLine();
        System.out.println("Ingrese el nombre del producto");
        name = input.nextLine();
        System.out.println("Ingrese el precio del producto");
        price = input.nextDouble();
        input.nextLine();
        System.out.println("Ingrese la cantidad del producto");
        quantity = input.nextInt();
        input.nextLine();
        System.out.println("Ingrese el estado del producto");
        state = input.nextBoolean();


    }

    // listar productos
    public static void getProducts(){
        System.out.println("Id: " + id + "\n" +
                "Nombre: " +  name + "\n" +
                "Precio: " + price + "\n" +
                "Cantidad: " + quantity + "\n" +
                "Estado: " + state);
    }

    // modificar productos
    public static void updateProducts(int findId){

        if(findId==id){

            //System.out.println("Ingrese el id del producto");
            //id = input.nextInt();
            //input.nextLine();
            System.out.println("Ingrese el nombre del producto");
            name = input.nextLine();
            System.out.println("Ingrese el precio del producto");
            price = input.nextDouble();
            input.nextLine();
            System.out.println("Ingrese la cantidad del producto");
            quantity = input.nextInt();
            input.nextLine();
            System.out.println("Ingrese el estado del producto");
            state = input.nextBoolean();
        }
        else {
            System.out.println("Producto no encontrado");
        }
    }

    //eliminar productos
    public static void deleteProducts(int deleteId){
        if(deleteId==id){

            int id =0;
            String name =" ";
            Double price =0.0;
            int quantity = 0;
            boolean state= false;
            System.out.println("Producto eliminado");
        }
        else {
            System.out.println("Producto no encontrado");
        }
    }



}
