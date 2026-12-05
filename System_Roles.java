class User {

    public String name;
    public String username;
    public String password;
    public int userID;
    public boolean signedIn;


    public void setName(String name){this.name = name;}

    public String getName(){return name;}

    public void setUsername(String Username){this.username = username;}

    public String getUsername(){return username;}

    public void setPassword(String password){this.password = password;} //can also be used for updating a password

    public String getPassword(){return password;}

    public void setUserID(int userID){this.userID = userID;}

    public void logout(){signedIn = false;}

    public void add_customer(Customer customer){Customer.addCustomer(customer);}

    public void create_order(Order order){order = new Order("now");}

    public void edit_order(Order order){
        //needs to be filled with order properties edit commands}
    }

    public void checkout(Order order){
        //need a point of reference to make this
    }

}

class Employee extends User{}

//class Manager extends User{
//
//    public void update_customer(Customer customer,String cName, String cPhoneNumber, String cAddress, String cPaymentType){
//
//        customer.setName(cName);
//        customer.setPhoneNumber(cPhoneNumber);
//        customer.setAddress(cAddress);
//        customer.setPaymentType(cPaymentType);
//
//    }
//
//    public void deleteCustomer(Customer customer){
//
//        customer = null;
//
//    }
//
//    public void add_employee(String eName, int eUserID, String ePassword, String eUserName) {
//
//        Employee employee = new Employee();
//        employee.setName(eName);
//        employee.setUsername(eUserName);
//        employee.setPassword(ePassword);
//        employee.setUserID(eUserID);
//
//    }
//
//    public void viewSales(){
//
//        //need the sales code to make this work.
//
//    };
//
//}

