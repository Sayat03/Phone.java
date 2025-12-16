package Practice;

public class Main {
public static void main(String[] args){
    Phone phone1 = new Phone("Samsung","Galaxy",450000);
    Phone phone2 = new Phone();
    phone2.setName("Iphone");
    phone2.setModel("15 Pro");
    phone2.setPrice(500000);
    System.out.println(phone1.getCategory());
    System.out.println(phone2.getCategory());

}}
