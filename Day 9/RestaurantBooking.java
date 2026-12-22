class Restaurant {
    String customerName;
    int tableNo;
    int no_of_person;
    int advance_Amount;
    public Restaurant(String customerName, int tableNo, int no_of_person, int advanceAmount) {
        this.customerName = customerName;
        this.tableNo = tableNo;
        this.no_of_person = no_of_person;
        this.advance_Amount = advanceAmount;
    }
    void displayBooking(){
        System.out.println("Customer Name: " + customerName);
        System.out.println("Table No: " + tableNo);
        System.out.println("No of Persons: " + no_of_person);
        System.out.println("Advance Amount: " + advance_Amount);

        if (advance_Amount >= 500) {
            System.out.println("Table Reserved Successfully!");
        } else {
            System.out.println("You have to pay 500 or above to book the table");
        }
    }
}
public class RestaurantBooking {
    public static void main(String[] args) {
        Restaurant customer = new Restaurant("HEMA", 5, 4, 2000);
        customer.displayBooking();
    }
}

