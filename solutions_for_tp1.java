class Number { 
    private int value; 
    public Number(int v) { 
        value = v; 
    } 
    public void increase(int a) { 
        value += a; 
    } 
    public void print() { 
        System.out.println(value); 
    } 
} 


class Book { 
    private String title; 
    private int pages; 
     
    public Book(String t, int p) { 
        title = t; 
        pages = p; 
    } 
     
    public void show() { 
       System.out.println("Book: " + title + ", Pages: " + pages); 
    } 
     
    public void addPages(int more) { 
        pages = pages + more;  
    } 
} 

class person{
    String name;
    int age;

    void  displayInfo(){
        System.out.println("the name is "+name);
        System.out.println("the age is "+age);
    }

}

class book{
   String title;
   String author;
   int year; 
   void  displayInfo(){
        System.out.println("the title is "+title);
        System.out.println("the author is "+author);
        System.out.println("the year is "+year);
    }
}


public class solutions_for_tp1{
    public static void main(String[] args) {
       //exo 1
       Number n1 = new Number(2); 
        System.out.print("n1 = "); 
        n1.print();  // n1=2
         
        Number n2 = new Number(5); 
        System.out.print("n2 = "); 
        n2.print(); //n2=5
         
        n1.increase(3); 
        System.out.print("n1 = "); 
        n1.print(); //n1=5
         
        System.out.println("n1 == n2 is " + (n1 == n2)); //false
         
        n1 = n2; 
        n2.increase(12); 
        System.out.print("n2 = "); 
        n2.print(); //17
        System.out.print("n1 = "); 
        n1.print(); //17
        System.out.println("n1 == n2 is " + (n1 == n2)); // true


        //exo 2

        Book b1 = new Book("Java", 300); 
        Book b2 = new Book("Python", 250); 
         
        b1.show();   
        b2.show(); 
        // b1.pages = 350; pages are private  
        //b1.show(10) ; has no arguments   
        // Book b3 = new Book();   missing arguments for the instructor
        b1.addPages(50); 
        b1.show();
        
        //exo 3
    }
}