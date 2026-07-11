import java.util.Scanner;

class BillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("         BILL GENERATOR         ");
        System.out.println("================================");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Product Name: ");
        String product = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Price per Item: ₹");
        double price = sc.nextDouble();

        double subtotal = qty * price;
        double gst = subtotal * 0.18; // 18% GST
        double total = subtotal + gst;

        System.out.println("k================================");
        System.out.println("              BILL              ");
        System.out.println("================================");
        System.out.println("Customer Name : " + name);
        System.out.println("Product Name  : " + product);
        System.out.println("Quantity      : " + qty);
        System.out.println("Price/Item    : ₹" + price);
        System.out.println("--------------------------------");
        System.out.println("Subtotal      : ₹" + subtotal);
        System.out.println("GST (18%)     : ₹" + gst);
        System.out.println("Total Amount  : ₹" + total);
        System.out.println("   Thank You! Visit Again :)");

        sc.close();
    }
}