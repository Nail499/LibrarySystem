public class Books  {
    private static int counter = 0;
    private int id;
    private String name;
    private String author;
    private boolean available;


    public int getId() {
        return id;
    }

   public void getInfo(){
       System.out.println("Book ID: " + id);
       System.out.println("Book Name: " + name);
       System.out.println("Book Author: " + author);
       System.out.println("Available Book: " + available);
   }

   public void borrowBook() throws BookException{
        if(available==true){
            System.out.println("Book Borrowed");
            available=false;
        }else {
            throw new BookException("Book Not Available");
        }

   }

   public void returnBook() throws BookException{
        if(available==false){
            System.out.println("Book Returned");
            available=true;
        }else {
            throw new BookException("Book was returned");
        }
   }

    public Books(String name, String author) {
        counter++;
        this.id=counter;
        this.name = name;
        this.author = author;
        this.available = true;
    }
}
