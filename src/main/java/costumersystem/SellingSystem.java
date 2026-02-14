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

    //atributos del cliente
    static  int idClient;
    static  String firstName;
    static  String secondName;
    static  String firstSurname;
    static  String secondSurname;
    static  String address;
    static  String phone;
    static  String cellPhone;
    static  boolean stateClient;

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

        createClients();
        getClients();
        System.out.println("Ingrese el id del cliente a actualizar");
        int idClient = input.nextInt();
        updateClients(idClient);

        System.out.println("Ingrese el id del cliente a eliminar");
        int deleteIdClient;
        input.nextLine();
        deleteClients(idClient);


    }

    // metodos de la clase producto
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

    // metodos de la clase cliente
    public static void createClients() {
        System.out.println("Ingrese el id del cliente");
        idClient = input.nextInt();
        input.nextLine();
        System.out.println("Ingrese el primer nombre del cliente");
        firstName = input.nextLine();
        System.out.println("Ingrese el segundo nombre del cliente");
        secondName = input.nextLine();
        input.nextLine();
        System.out.println("Ingrese el primer apellido  del cliente");
        firstSurname = input.nextLine();
        input.nextLine();
        System.out.println("Ingrese el segundo apellido del cliente");
        secondSurname = input.nextLine();
        input.nextLine();
        System.out.println("Ingrese la dirección del cliente");
        address = input.nextLine();
        input.nextLine();
        System.out.println("Ingrese el numero de telefono del cliente");
        phone = input.nextLine();
        input.nextLine();
        System.out.println("Ingrese el numero de celular del cliente");
        cellPhone = input.nextLine();
        input.nextLine();
        System.out.println("Ingrese el estado del cliente");
        stateClient = input.nextBoolean();
    }

    // listar clientes
    public static void getClients(){
        System.out.println("Id: " + idClient + "\n" +
                "Primer Nombre: " +  firstName + "\n" +
                "Segundo Nombre: " + secondName + "\n" +
                "Primer Apellido: " + firstSurname + "\n" +
                "Segundo Apellido: " + secondSurname + "\n" +
                "Dirección: " + address + "\n" +
                "Telefono: " + phone + "\n" +
                "Celular: " + cellPhone + "\n" +
                "Estado Cliente: " + stateClient

        );
    }

    // modificar productos
    public static void updateClients(int findIdClient){

        if(findIdClient==idClient){

            System.out.println("Ingrese el id del cliente");
            idClient = input.nextInt();
            input.nextLine();
            System.out.println("Ingrese el primer nombre del cliente");
            firstName = input.nextLine();
            System.out.println("Ingrese el segundo nombre del cliente");
            secondName = input.nextLine();
            input.nextLine();
            System.out.println("Ingrese el primer apellido  del cliente");
            firstSurname = input.nextLine();
            input.nextLine();
            System.out.println("Ingrese el segundo apellido del cliente");
            secondSurname = input.nextLine();
            input.nextLine();
            System.out.println("Ingrese la dirección del cliente");
            address = input.nextLine();
            input.nextLine();
            System.out.println("Ingrese el numero de telefono del cliente");
            phone = input.nextLine();
            input.nextLine();
            System.out.println("Ingrese el numero de celular del cliente");
            cellPhone = input.nextLine();
            input.nextLine();
            System.out.println("Ingrese el estado del cliente");
            stateClient = input.nextBoolean();
        }
        else {
            System.out.println("Cliente no encontrado");
        }
    }

    //eliminar clientes
    public static void deleteClients(int deleteIdClient){
        if(deleteIdClient==id){

            int idClient =0;
            String firstName =" ";
            String secondName =" ";
            String firstSurname =" ";
            String secondSurname =" ";
            String address =" ";
            String phone =" ";
            String celPhone =" ";
            boolean stateClient= false;


            System.out.println("Cliente eliminado");
        }
        else {
            System.out.println("Cliente no encontrado");
        }






}
