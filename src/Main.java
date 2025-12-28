public class Main {
    public static void main(String[] args) throws BookException {
        Books kitab1 = new Books("BirinciKitab","Ibadov Nail");
        Books kitab2 = new  Books("IkinciKitab","Ibadov Nail");
        Books kitab3 = new  Books("UcuncuKitab","Ibadov Nail");
        Books kitab4 = new  Books("DorduncuKitab","Ibadov Nail");

        System.out.println(kitab1.getId());

       kitab2.borrowBook();
       kitab2.returnBook();
       kitab2.returnBook();



    }
}
