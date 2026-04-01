import java.util.*;

class Product {
    String name;
    int quantity;
}

class Warehouse {
    String name;
    Clerk clerk;
    List<Product> products;

    void addProduct(Product p) {}
    void removeProduct(Product p) {}
}

class Clerk {
    String name;
    Warehouse warehouse;

    void receiveProduct(Product p, int qty) {}
    void issueProduct(Product p, int qty) {}
    void generateStockReport() {}
    void generateClerkReport(Date start, Date end) {}
    void doInventoryCheck(Product p, int actualQty) {}
}

class IncomingInvoice {
    Date date;
    Map<Product, Integer> items;
    String supplier;

    void print() {}
}

class OutgoingInvoice {
    Date date;
    Map<Product, Integer> items;
    String receiver;

    void print() {}
}

class Report {
    Date startDate;
    Date endDate;

    void generate() {}
}

class StockReport extends Report {
    List<Product> products;

    void generate() {}
}

class ClerkReport extends Report {
    int totalIn;
    int totalOut;

    void generate() {}
}

class InventoryCheck {
    Product product;
    int actualQty;
    Date date;

    void checkDifference() {}
}
