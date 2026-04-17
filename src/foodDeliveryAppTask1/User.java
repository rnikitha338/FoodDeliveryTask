package foodDeliveryAppTask1;


//Base Class
class user {
 int userId;
 String name;

 public user(int userId, String name) {
     this.userId = userId;
     this.name = name;
     System.out.println("User Account Created Successfully");
 }

 public void showUserDetails() {
     System.out.print("User ID: " + userId + ", Name: " + name);
 }
}

//Single Inheritance
class Customer extends user {
 String address;

 public Customer(int userId, String name, String address) {
     super(userId, name);
     this.address = address;
 }

 public void showCustomerDetails() {
     super.showUserDetails();
     System.out.println(", Address: " + address);
 }
}

//Multilevel Inheritance
class PremiumCustomer extends Customer {
 double discount;

 public PremiumCustomer(int userId, String name, String address, double discount) {
     super(userId, name, address);
     this.discount = discount;
 }

 public void calculateBill(double amount) {
     if (amount <= 0) {
         System.out.println("Invalid amount");
     } else if (this.discount > 50) {
         System.out.println("Invalid discount");
     } else {
         double finalBill = amount - (amount * (discount / 100));
         System.out.println("Final bill after discount: " + finalBill);
     }
 }
}

//Hierarchical Inheritance
class DeliveryPartner extends user {
 String vehicleType;

 public DeliveryPartner(int userId, String name, String vehicleType) {
     super(userId, name);
     this.vehicleType = vehicleType;
 }

 public void deliverOrder() {
     System.out.println("Order delivered using " + vehicleType);
 }
}

class Admin extends user {
 public Admin(int userId, String name) {
     super(userId, name);
 }

 public void addUser() {
     System.out.println("New user added successfully");
 }
}