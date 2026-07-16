package prjt;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class User {

    String username;
    String password;
    long mobile;
    double balance;
    int upiPin;
    LocalDate blockedUntil;
    LocalDate blockUntil;

    Book[] favorites = new Book[10];
    Book[] borrowed = new Book[10];
    LocalDate[] borrowDate = new LocalDate[10];

    int favCount = 0;
    int borrowCount = 0;

    User(String u,String p,long m){
        username = u;
        password = p;
        mobile = m;

        Random r = new Random();
        balance = 500 + r.nextInt(1500); // random balance for each user

        upiPin = 1234;   // same UPI PIN for all users

        blockedUntil = null;
    }

    
    String getUsername(){
        return username;
    }

    String getPassword(){
        return password;
    }

    long getMobile(){
        return mobile;
    }
}
class Book{

    String title;
    String author;
    String genre;
    String languages;
    int year;
    int borrowCount;
    double price;

    Book(String title,String author,String genre,String languages,int year,int borrowCount,double price){
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.languages = languages;
        this.year = year;
        this.borrowCount = borrowCount;
        this.price = price;
    }
}
public class Library {
	static Scanner sc=new Scanner(System.in);
	static int upiPin = 1234;
	static String mobile = "9876543210";
	static int count=0;
	//static int userIndex = -1;0\
	static User[] users=new User[100];
	static Book[] books = new Book[11];
	
	static  final String Reset="\u001B[0m";
	static final String Green="\u001B[32m";
	static final String Red="\u001B[31m";
	static final String Yellow="\u001B[33m";
	static final String Purple="\u001B[35m";
	static final String Blue="\u001B[34m";
	static final String Cyan="\u001B[36m";
	static final String Bright_Blue="\u001B[94m";
	static final String Pink="\u001B[96m";
	static final String Bright_Yellow="\u001B[93m";
	
	static void search(int userIndex){

		header("HOME MENU",userIndex);

	    sc.nextLine();

	    System.out.println(Yellow+"Enter book title or genre"+Reset);
	    System.out.println(Yellow+"Enter 0 to go Home"+Reset);

	    System.out.print(Blue+"Search : "+Reset);

	    String input = sc.nextLine();

	    if(input.equals("0")){
	        homeMenu(userIndex);
	        return;
	    }

	    input = input.toLowerCase();

	    boolean found = false;

	    for(int i=0;i<books.length;i++){

	        if(books[i].title.toLowerCase().contains(input)){

	            showBookDetails(books[i], userIndex, books[i].genre);
	            found = true;
	            break;
	        }

	        if(books[i].genre.toLowerCase().contains(input)){

	            showGenre(books[i].genre, userIndex);
	            found = true;
	            break;
	        }
	    }

	    if(!found){

	        System.out.println("No results found");

	        System.out.println("1. Try Again");
	        System.out.println("2. Home Menu");

	        int c = sc.nextInt();

	        if(c==1){
	            search(userIndex);
	        }
	        else{
	            homeMenu(userIndex);
	        }
	    }
	}
	
	static boolean mobileExists(long mobile){

	    for(int i=0;i<count;i++){

	        if(users[i].getMobile() == mobile){
	            return true;
	        }
	    }

	    return false;
	}
	
	static void divider(){
	    System.out.println(Cyan+"-------------------------------------------------"+Reset);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		books[0] = new Book("Harry Potter","J.K.Rowling","Fiction","English,Hindi",1997,120,300);
		books[1] = new Book("The Alchemist","Paulo Coelho","Drama","English,Spanish",1988,95,250);
		books[2] = new Book("The Hunger Games","Suzi","Fiction","English",1997,200,850);
		books[3] = new Book("A Tale of Two Cities","Charles Dickens","Fiction","English",1859,150,600);
		books[4] = new Book("Sherlock Holmes","Arthur Conan Doyle","Thriller","English",1892,110,280);
		books[5] = new Book("Hamlet","William Shakespeare","Drama","English",1603,80,200);
		books[6] = new Book("Dracula","Bram Stoker","Thriller","English",1897,70,270);
		books[7] = new Book("Pride and Prejudice","Jane Austen","Drama","English",1813,60,220);
		books[8] = new Book("Programming with Java","Balaguruswamy","Tech","English",1998,110,800);
		books[9] = new Book("Java:The Complete Reference","Kathy Sierra","Tech","English",2003,80,500);
		books[10] = new Book("Head First Java","Kathy Sierra","Tech","English",2003,90,750);
		users[0]=new User("local", "123", 9876543210L);
        users[1]=new User("sam", "456", 9123456789L);
        count=2;
//        for(int i=1;i<=10;i++) {
//        	System.out.print(".");
//        try {
//			Thread.sleep(1000);
//			
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//        }
//        System.out.println(Cyan+"======================================"+Reset);
//        System.out.println(Purple+"      WELCOME TO DIGITAL LIBRARY      "+Reset);
//        System.out.println(Cyan+"======================================"+Reset);
        System.out.println(Cyan+"=================================================="+Reset);
        System.out.println(Purple+"              WELCOME TO DIGITAL LIBRARY          "+Reset);
        System.out.println(Cyan+"=================================================="+Reset);
        System.out.println(Yellow+"   Borrow | Read | Learn | Explore Knowledge      "+Reset);
        System.out.println(Cyan+"=================================================="+Reset);

        System.out.print("Loading Library");

        for(int i=0;i<5;i++){
            try{
                Thread.sleep(400);
            }catch(Exception e){}
            System.out.print(".");
        }

        System.out.println("\n");
        display();
	}
	static void display(){

		header("HOME MENU",0);

	    System.out.println(Green+"1. Signin"+Reset);
	    System.out.println(Green+"2. Signup"+Reset);
	    System.out.println(Green+"3. Admin Panel"+Reset);
	    System.out.println(Green+"4. Exit"+Reset);

	    System.out.print(Blue+"Select Option : "+Reset);

	    int choice = sc.nextInt();

	    if(choice==1)
	        signinmethod();
	    else if(choice==2)
	        signup();
	    else if(choice==3)
	        adminView();
	    else if(choice==4){
	        System.out.println(Yellow+"Thank you for using Digital Library"+Reset);
	        System.exit(0);
	    }
	    else{
	        System.out.println(Red+"Invalid Input"+Reset);
	        display();
	    }
	}
	
	static boolean validUsername(String username){

	    if(username.length() < 8){
	        return false;
	    }

	    for(int i=0;i<username.length();i++){

	        char c = username.charAt(i);

	        if(!Character.isLetterOrDigit(c)){
	            return false;
	        }
	    }

	    return true;
	}
	
	static void signup() {

	    String username="";
	    String password="";
	    long mobile=0;

	    while(true){

	        // USERNAME
	        while(true){

	            System.out.println("Enter username (alphanumeric, min 8 characters)");
	            username=sc.next();

	            if(!validUsername(username)){
	                System.out.println("Username must be alphanumeric and minimum 8 characters");
	                continue;
	            }

	            if(userExists(username)){
	                System.out.println("Account already exists");
	                System.out.println("1.Login");
	                System.out.println("2.Try another username");

	                int ch=sc.nextInt();

	                if(ch==1){
	                    signinmethod();
	                    return;
	                }
	                else{
	                    continue;
	                }
	            }

	            System.out.println("Valid username");
	            break;
	        }


	        // PASSWORD
	        while(true){

	            System.out.println("Enter password");
	            System.out.println("Type 'back' to change username");

	            password=sc.next();

	            if(password.equalsIgnoreCase("back")){
	                break;
	            }

	            if(checkPassword(password)){

	                System.out.println("Confirm password");
	                String confirm=sc.next();

	                if(password.equals(confirm)){
	                    System.out.println("Password confirmed");
	                    break;
	                }
	                else{
	                    System.out.println("Passwords do not match");
	                }
	            }
	            else{
	                System.out.println("Password must contain:");
	                System.out.println("1 Uppercase");
	                System.out.println("1 Lowercase");
	                System.out.println("1 Digit");
	                System.out.println("1 Symbol");
	                System.out.println("Minimum 8 characters");
	            }
	        }

	        if(password.equalsIgnoreCase("back")){
	            continue;
	        }


	        // MOBILE
	        while(true){

	            System.out.println("Enter mobile");
	            mobile=sc.nextLong();

	            long firstDigit=mobile;
	            while(firstDigit>=10){
	                firstDigit/=10;
	            }

	            long temp=mobile;
	            int digits=0;

	            while(temp>0){
	                digits++;
	                temp/=10;
	            }

	            if(digits!=10 || !(firstDigit==6 || firstDigit==7 || firstDigit==8 || firstDigit==9)){
	                System.out.println("Mobile must be 10 digits and start with 6,7,8 or 9");
	                continue;
	            }

	            if(mobileExists(mobile)){
	                System.out.println("Mobile already registered");
	                System.out.println("1.Login");
	                System.out.println("2.Enter another mobile");

	                int ch=sc.nextInt();

	                if(ch==1){
	                    signinmethod();
	                    return;
	                }
	                else{
	                    continue;
	                }
	            }

	            System.out.println("Valid mobile number");
	            break;
	        }

	        users[count]=new User(username,password,mobile);
	        count++;

	        System.out.println("Signup Successful");
	        display();
	        return;
	    }
	}
	
	static int generateOTP(){
    	Random r = new Random();
   	 int otp = r.nextInt(9000) + 1000;   // 4 digit OTP
    	System.out.println("OTP Sent : " + otp); // for testing
   	 return otp;
	}
	
	static void signinmethod() {

	    System.out.print("Enter UserID : ");
	    String email = sc.next();
	    System.out.print("Enter password : ");
	    String pass = sc.next();

	    boolean found = false;

	    for(int i=0; i<count; i++) {

	        if(email.equals(users[i].getUsername())) {

	            found = true;

	            if(pass.equals(users[i].getPassword())) {
		            	System.out.println("Welcome " + email);
		            	homeMenu(i);   // i = index of logged-in user
	                return;
	            }
	            else {
	            	System.out.println("Wrong password");
	            	while(true) {
//		            	System.out.println("Wrong password");
		            	System.out.println("1. Try again");
		            	System.out.println("2. Forgot password");
		            	System.out.println("3. Signup");
		            	System.out.println("4. Main Menu");
	
		            	int choice = sc.nextInt();
	
		            	if(choice == 1){
		            	    signinmethod();
		            	    return;
		            	}
	
		            	else if(choice == 2){
	
		            	    long mob = users[i].getMobile();
		            	    long last4 = mob % 10000;
	
		            	    System.out.println("Enter your mobile number ending with ****" + last4);
	
		            	    long entered = sc.nextLong();
	
		            	    if(entered == mob){
		            	    	
		            	    	int otp = generateOTP();

		    					while(true){

		        System.out.println("Enter OTP:");
		        int otp1 = sc.nextInt();

		        if(otp1 == otp){
		            System.out.println("Valid OTP");

		            System.out.println("Enter new password");
        	    	
        	    	String newpass;

        	    	while(true){

        	    	    newpass = sc.next();

        	    	    if(checkPassword(newpass)){

        	    	        System.out.println("Confirm password");
        	    	        String confirm = sc.next();

        	    	        if(newpass.equals(confirm)){
        	    	            users[i].password = newpass;
        	    	            System.out.println("Password updated successfully");
        	    	            System.out.print("Redirecting to main menu...");
        	    	            for(int k=1;k<=3;k++) {
	        	    	            	System.out.print(".");
	        	    	            try {
	        	    	    			Thread.sleep(700);
	        	    	    			
	        	    	    		} catch (InterruptedException e) {
	        	    	    			e.printStackTrace();
	        	    	    		}
	        	    	            }
        	    	            display();
        	    	            break;
        	    	        }
        	    	        else{
        	    	            System.out.println("Passwords do not match. Try again.");
        	    	        }
        	    	    }
        	    	    else{
        	    	        System.out.println("Password must contain:");
        	    	        System.out.println("1 Uppercase");
        	    	        System.out.println("1 Lowercase");
        	    	        System.out.println("1 Digit");
        	    	        System.out.println("1 Symbol");
        	    	        System.out.println("Minimum 8 characters");
        	    	    }
        	    	}
        	        //String newpass = sc.next();

        	        users[i].password = newpass;

        	        System.out.println("Password updated successfully");
        	        System.out.println("Redirecting to main menu...");
        	        for(int k=1;k<=10;k++) {
                	System.out.print(".");
                try {
        			Thread.sleep(1000);
        			
        		} catch (InterruptedException e) {
        			e.printStackTrace();
        		}
                }
        	        display();
        	    }
        	    else {
        	        System.out.println("Mobile number does not match");
        	        display();
        	    }
        	    return;
        	}
		        }
		        else{
		            System.out.println("Invalid OTP. Try again");
		        }
		    }
	
		            	    	
	
		            	else if(choice == 3){
		            	    signup();
		            	    return;
		            	}
	
		            	else if(choice == 4){
		            	    display();
		            	    return;
		            	}
		            	else {
		        	    		System.out.println("INVALID INPUT\nPlease Enter Valid Input");
		        	    }
	            	  }
	            	}
	        }
	        
	    }

	    if(!found) {
	    		while(true) {
	        System.out.println("Username not found");
	        System.out.println("1. Try Again");
	        System.out.println("2. Signup");
	        System.out.println("3. Back to Main Menu");

	        int a = sc.nextInt();

	        if(a == 1){
	            signinmethod();
	            return;
	        }
	        else if(a == 2){
	            signup();
	            return;
	        }
	        else if(a == 3){
	            display();
	            return;
	        }
	        	else {
		    		System.out.println("INVALID INPUT\nPlease Enter Valid Input\n");
		    }
	    		}
	    }
	}
	
	
	static void adminView(){

		
		
	    System.out.println("Enter admin password");
	    String adminPass = sc.next();

	    if(!adminPass.equals("admin123")){
	        System.out.println("Wrong admin password");
	        display();
	        return;
	    }

	    while(true){

	    	header("ADMIN MENU",0);
	    	System.out.println(Cyan + "\n====== ADMIN PANEL ======" + Reset);

	    	System.out.println(Green + "1. Add New Book" + Reset);
	    	System.out.println(Green + "2. Delete Book" + Reset);
	    	System.out.println(Green + "3. Edit Book Details" + Reset);
	    	System.out.println(Green + "4. View Users" + Reset);

	    	System.out.println(Yellow + "5. Logout" + Reset);

	    	System.out.print(Blue + "Select option: " + Reset);

	        int choice = sc.nextInt();

	        switch(choice){

	            case 1: addBook(); break;
	            case 2: deleteBook(); break;
	            case 3: editBook(); break;
	            case 4: viewUsers(); break;
	            case 5: display(); return;

	            default:
	            	System.out.println(Red+"Invalid option"+Reset);
	        }
	    }
	}
	static void viewUsers(){

	    if(count == 0){
	        System.out.println("No users registered");
	        return;
	    }

	    System.out.println("\nRegistered Users:");

	    for(int i=0;i<count;i++){

	        long mobile = users[i].getMobile();
	        long last4 = mobile % 10000;

	        System.out.println(users[i].getUsername() + "  ******" + last4);
	    }
	}
	
	static void addBook(){

	    sc.nextLine();

	    String title;

	    while(true){

	        System.out.println("Enter Book Title");
	        title = sc.nextLine();

	        title = capitalizeTitle(title);

	        if(bookExists(title)){
	            System.out.println("Book already exists in library");
	            continue;
	        }

	        break;
	    }

	    System.out.println("Enter Author");
	    String author = sc.nextLine();

	    System.out.println("Enter Genre");
	    String genre = sc.nextLine();

	    System.out.println("Enter Languages");
	    String languages = sc.nextLine();

	    System.out.println("Enter Year");
	    int year;

	    while(true){

	        System.out.println("Enter Year (4 digits)");
	        year = sc.nextInt();

	        if(year >= 1000 && year <= LocalDate.now().getYear()) {
	            break;
	        }
	        else{
	            System.out.println("Invalid year. Please enter a  valid 4-digit year.");
	        }
	    }

	    System.out.println("Enter Price");
	    double price = sc.nextDouble();

	    Book newBook = new Book(title,author,genre,languages,year,0,price);

	    Book[] newArr = new Book[books.length+1];

	    for(int i=0;i<books.length;i++){
	        newArr[i] = books[i];
	    }

	    newArr[books.length] = newBook;

	    books = newArr;

	    System.out.println("Book added successfully");
	}
	static boolean bookExists(String title){

	    for(int i=0;i<books.length;i++){

	        if(books[i].title.equalsIgnoreCase(title)){
	            return true;
	        }
	    }

	    return false;
	}
	static String capitalizeTitle(String title){

	    String[] words = title.split(" ");
	    String result = "";

	    for(int i=0;i<words.length;i++){

	        if(words[i].length() > 0){
	            result += Character.toUpperCase(words[i].charAt(0)) +
	                      words[i].substring(1).toLowerCase() + " ";
	        }
	    }

	    return result.trim();
	}
	
	static void deleteBook(){

	    for(int i=0;i<books.length;i++){
	        System.out.println((i+1) + ". " + books[i].title);
	    }

	    System.out.println("Select book to delete");
	    int choice = sc.nextInt();

	    if(choice < 1 || choice > books.length){
	    	System.out.println(Red+"Invalid selection"+Reset);
	        return;
	    }

	    Book[] newArr = new Book[books.length-1];

	    int k = 0;

	    for(int i=0;i<books.length;i++){

	        if(i != choice-1){
	            newArr[k++] = books[i];
	        }
	    }

	    books = newArr;

	    System.out.println("Book deleted successfully");
	}
	
	static void editBook(){

	    for(int i=0;i<books.length;i++){
	        System.out.println((i+1) + ". " + books[i].title);
	    }

	    System.out.println("Select book to edit");
	    int choice = sc.nextInt();

	    if(choice < 1 || choice > books.length){
	    	System.out.println(Red+"Invalid selection"+Reset);
	        return;
	    }

	    Book b = books[choice-1];

	    sc.nextLine();

	    System.out.println("Enter new title");
	    b.title = sc.nextLine();

	    System.out.println("Enter new author");
	    b.author = sc.nextLine();

	    System.out.println("Enter new genre");
	    b.genre = sc.nextLine();

	    System.out.println("Enter new language");
	    b.languages = sc.nextLine();

	    System.out.println("Enter new year");
	    while(true){
	        int year = sc.nextInt();
	        if(year>=1000 && year<=LocalDate.now().getYear()){
	            b.year = year;
	            break;
	        }
	    }

	    System.out.println("Enter new price");
	    b.price = sc.nextDouble();

	    System.out.println("Book updated successfully");
	}
	
	
	static void homeMenu(int userIndex){

	    while(true){

	    	header("HOME MENU",userIndex);

	        System.out.println(Green+"1. Search Books"+Reset);
	        System.out.println(Green+"2. Browse Books"+Reset);
	        System.out.println(Green+"3. Favorites"+Reset);
	        System.out.println(Green+"4. My Books"+Reset);
	        System.out.println(Green+"5. My Profile"+Reset);
	        System.out.println(Green+"6. Help & Support"+Reset);
	        System.out.println(Green+"7. Logout"+Reset);

	        System.out.print(Blue+"Choose Option : "+Reset);

	        int choice = sc.nextInt();

	        switch(choice){

	            case 1: search(userIndex); break;
	            case 2: browseBooks(userIndex); break;
	            case 3: favorites(userIndex); break;
	            case 4: myBooks(userIndex); break;
	            case 5: myProfile(userIndex); break;
	            case 6: help(); break;
	            //case 7: 
	            case 7:
	                System.out.print(Yellow+"Logging out"+Reset);

	                for(int i=0;i<3;i++){
	                    try{Thread.sleep(500);}catch(Exception e){}
	                    System.out.print(".");
	                }

	                System.out.println();
	                display();
	                return;

	            default:
	                System.out.println(Red+"Invalid Input"+Reset);
	        }
	    }
	}
	static void browseBooks(int userIndex){

	    showPopularBooks();

	    System.out.println(Cyan + "\n--- Genres ---" + Reset);

	    System.out.println(Green + "1. Drama" + Reset);
	    System.out.println(Green + "2. Thriller" + Reset);
	    System.out.println(Green + "3. Fiction" + Reset);
	    System.out.println(Green + "4. Tech" + Reset);

	    System.out.println(Yellow + "9. Back" + Reset);
	    System.out.println(Yellow + "0. Main Menu" + Reset);

	    System.out.println(Blue + "Select any Genre: " + Reset);
	    	
	    int genre = sc.nextInt();

	    if(genre == 1){
	        showGenre("Drama", userIndex);
	    }
	    else if(genre == 2){
	        showGenre("Thriller", userIndex);
	    }
	    else if(genre == 3){
	        showGenre("Fiction", userIndex);
	    }
	    else if(genre == 4) {
	    		showGenre("Tech", userIndex);
	    }
	    else if(genre == 9){
	        homeMenu(userIndex);   // go back to genre page
	    }

	    else if(genre == 0){
	    		homeMenu(userIndex);   // main menu
	    }
	    else {
	    	System.out.println(Red+"Invalid option"+Reset);
	    	browseBooks(userIndex);
	    }
	    
	}
	static void showPopularBooks(){

	    for(int i=0;i<books.length-1;i++){
	        for(int j=i+1;j<books.length;j++){

	            if(books[i].borrowCount < books[j].borrowCount){

	                Book temp = books[i];
	                books[i] = books[j];
	                books[j] = temp;
	            }
	        }
	    }

	    System.out.println("\nMost Borrowed Books:");

	    for(int i=0;i<3;i++){
	        System.out.println(books[i].title);
	    }
	}
	static void showBookDetails(Book b, int userIndex, String genre){

		header("HOME MENU",userIndex);

		System.out.println(Cyan+"\n========= BOOK DETAILS ========="+Reset);

		System.out.println(Green+"Title      : "+b.title+Reset);
		System.out.println(Green+"Author     : "+b.author+Reset);
		System.out.println(Green+"Genre      : "+b.genre+Reset);
		System.out.println(Green+"Languages  : "+b.languages+Reset);
		System.out.println(Green+"Year       : "+b.year+Reset);
		System.out.println(Green+"Price      : Rs."+b.price+Reset);

		System.out.println(Cyan+"==============================="+Reset);

	    if(isFavorite(userIndex,b)){
	        System.out.println("1. Remove from Favorites");
	    }
	    else{
	        System.out.println("1. Add to Favorites");
	    }

	    System.out.println("2. Borrow Now");
	    System.out.println(Yellow + "9. Back" + Reset);
		System.out.println(Yellow + "0. Main Menu" + Reset);

	    int c = sc.nextInt();

	    if(c == 1){

	        if(isFavorite(userIndex,b)){
	            removeFavorite(userIndex,b);
	            System.out.println("Removed from favorites");
	        }
	        else{
	            users[userIndex].favorites[users[userIndex].favCount] = b;
	            users[userIndex].favCount++;
	            System.out.println("Book added to favorites");
	        }

	        showBookDetails(b,userIndex,genre);
	    }

	    else if(c == 2){

		    	// check if already borrowed
		    	for(int i=0;i<users[userIndex].borrowCount;i++){
		    	    if(users[userIndex].borrowed[i] == b){
		    	        System.out.println("You already borrowed this book");
		    	        showBookDetails(b,userIndex,genre);
		    	        return;
		    	    }
		    	}
	
		    	System.out.println("Book Price : Rs."+b.price);
	
		    	boolean paid = payment(sc, b.price, userIndex);
	
		    	if(!paid){
		    	    System.out.println("Borrow Cancelled");
		    	    showBookDetails(b,userIndex,genre);
		    	    return;
		    	}

	        users[userIndex].borrowed[users[userIndex].borrowCount] = b;
	        users[userIndex].borrowDate[users[userIndex].borrowCount] = LocalDate.now();
	        users[userIndex].borrowCount++;

	        b.borrowCount++;

	        System.out.println("Book borrowed successfully");
	        showBookDetails(b,userIndex,genre);
	    }
	    else if(c == 9){
	        showGenre(genre, userIndex);   // go back to genre page
	    }

	    else if(c == 0){
	    		homeMenu(userIndex);   // main menu
	    }
	    else {
	    	System.out.println("INVALID INPUTS\nPlease Enter Valid Input");
	    	showBookDetails(b,userIndex,genre);
	    }
	}
	static void showGenre(String genre, int userIndex){

	    System.out.println("\nBooks in " + genre + " genre:");

	    int[] indexMap = new int[books.length];
	    int k = 0;

	    for(int i=0;i<books.length;i++){

	        if(books[i].genre.equalsIgnoreCase(genre)){

	        	System.out.println(
	        			Green+(k+1)+". "+books[i].title+Reset+
	        			" | Author: "+books[i].author+
	        			" | Borrowed: "+books[i].borrowCount+" times"
	        			);

	            indexMap[k] = i;   // store actual index
	            k++;
	        }
	    }
	    System.out.println(Yellow + "9. Back" + Reset);
		System.out.println(Yellow + "0. Main Menu" + Reset);

	    if(k == 0){
	        System.out.println("No books found");
	        return;
	    }

	    System.out.println("Select a book");
	    int choice = sc.nextInt();

	    if(choice>=1 && choice<=k){
	        showBookDetails(books[indexMap[choice-1]], userIndex, genre);
	    }
	    else if(choice == 9){
	        browseBooks(userIndex);   // go back to genre page
	    }

	    else if(choice == 0){
	    		homeMenu(userIndex);   // main menu
	    }
	    else {
	    	System.out.println(Red+"Invalid option"+Reset);
	    		showGenre(genre,userIndex);
	    }
	}
	static void favorites(int userIndex){
		
		header("HOME MENU",userIndex);
		
	    System.out.println("\nYour Favorite Books:");

	    if(users[userIndex].favCount == 0){
	        System.out.println("No favorites yet");
	        System.out.println("Enter anything to exit");
	        String s=sc.next();
	        return;
	    }

	    for(int i=0;i<users[userIndex].favCount;i++){
	        System.out.println((i+1) + ". " + users[userIndex].favorites[i].title);
	    }

	    System.out.println("Select a book to remove (enter any other number to exit)");

	    int choice = sc.nextInt();

	    if(choice>0 && choice<=users[userIndex].favCount){

	        Book b = users[userIndex].favorites[choice-1];

	        
	        removeFavorite(userIndex,b);

	        System.out.println("Removed from favorites");
	    }
	}
	static void myBooks(int userIndex){

		header("HOME MENU",userIndex);

	    if(users[userIndex].borrowCount == 0){
	        System.out.println("No borrowed books");
	        return;
	    }

	    for(int i=0;i<users[userIndex].borrowCount;i++){
		    	LocalDate borrow = users[userIndex].borrowDate[i];
		    	LocalDate valid = borrow.plusDays(7);
	
		    	System.out.println(users[userIndex].borrowed[i].title +
		    	" (Valid till " + valid + ")");
	    }
	}
	static void myProfile(int userIndex){

		header("HOME MENU",userIndex);
	    System.out.println("1. Purchased Books Validity Expired");
	    System.out.println("2. Change Password");
	    System.out.println("3. Change Mobile Number");
	    System.out.println(Yellow + "4. Back" + Reset);

	    int c = sc.nextInt();

	    if(c==1){
	        checkExpiredBooks(userIndex);
	    }

	    else if(c==2){

	        int attempts = 3;

	        while(attempts > 0){

	            System.out.println("Enter current password");
	            String oldPass = sc.next();

	            if(oldPass.equals(users[userIndex].password)){
	                break;
	            }

	            attempts--;
	            System.out.println("Incorrect password. Attempts left: " + attempts);

	            if(attempts == 0){
	                System.out.println("Too many failed attempts");
	                return;
	            }
	        }

	        while(true){

	            System.out.println("Enter new password");
	            String newpass = sc.next();

	            if(checkPassword(newpass)){

	                System.out.println("Confirm password");
	                String confirm = sc.next();

	                if(newpass.equals(confirm)){
	                    users[userIndex].password = newpass;
	                    System.out.println("Password updated successfully");
	                    System.out.println("Redirecting to Profile Page...");
	                    myProfile(userIndex);
	                    break;
	                }
	                else{
	                    System.out.println("Passwords do not match. Try again.");
	                }
	            }
	            else{
	                System.out.println("Password must contain:");
	                System.out.println("1 Uppercase");
	                System.out.println("1 Lowercase");
	                System.out.println("1 Digit");
	                System.out.println("1 Symbol");
	                System.out.println("Minimum 8 characters");
	            }
	        }
	    }

	    else if(c==3){

	        int attempts = 3;

	        while(attempts > 0){

	            System.out.println("Enter current mobile number");
	            long oldMobile = sc.nextLong();

	            if(oldMobile == users[userIndex].mobile){
	                changeMobile(userIndex);
	                return;
	            }

	            attempts--;
	            System.out.println("Incorrect mobile number. Attempts left: " + attempts);

	            if(attempts == 0){
	                System.out.println("Too many failed attempts");
	            }
	        }
	    }
	}
	static void help(){

	    System.out.println("\n--- Help & Support ---");
	    System.out.println("Call : 1037892716");
	    System.out.println("Mail : library@gmail.com");
	    System.out.println("Instagram : library_in");
	    System.out.println("Enter anything to exit");
	    String s=sc.next();
	}
	
	static boolean userExists(String username){

	    for(int i=0;i<count;i++){
	        if(users[i].getUsername().equals(username)){
	            return true;
	        }
	    }
	    
	    return false;
	}
	static boolean checkPassword(String p){

	    boolean hasUpper = false;
	    boolean hasLower = false;
	    boolean hasDigit = false;
	    boolean hasSymbol = false;

	    if(p.length() < 8){
	        return false;
	    }

	    for(int i=0;i<p.length();i++){

	        char c = p.charAt(i);

	        if(Character.isUpperCase(c)){
	            hasUpper = true;
	        }
	        else if(Character.isLowerCase(c)){
	            hasLower = true;
	        }
	        else if(Character.isDigit(c)){
	            hasDigit = true;
	        }
	        else{
	            hasSymbol = true;
	        }
	    }

	    return hasUpper && hasLower && hasDigit && hasSymbol;
	}
	static boolean isFavorite(int userIndex, Book b){

	    for(int i=0;i<users[userIndex].favCount;i++){
	        if(users[userIndex].favorites[i] == b){
	            return true;
	        }
	    }

	    return false;
	}
	static void removeFavorite(int userIndex, Book b){

	    for(int i=0;i<users[userIndex].favCount;i++){

	        if(users[userIndex].favorites[i] == b){

	            for(int j=i;j<users[userIndex].favCount-1;j++){
	                users[userIndex].favorites[j] = users[userIndex].favorites[j+1];
	            }

	            users[userIndex].favCount--;
	            break;
	        }
	    }
	}
	static void checkExpiredBooks(int userIndex){
		
		System.out.println("\nExpired Books:");
		
		boolean found = false;
		
		for(int i=0;i<users[userIndex].borrowCount;i++){
			
			LocalDate borrow = users[userIndex].borrowDate[i];
			
			if(borrow.plusDays(7).isBefore(LocalDate.now())){
				
				System.out.println(users[userIndex].borrowed[i].title);
				found = true;
			}
		}
		
		if(!found)
			System.out.println("No expired books");
	}
	
	static void changeMobile(int userIndex){

	    long mobile;

	    while(true){

	        System.out.println("Enter new mobile number");
	        mobile = sc.nextLong();

	        long firstDigit = mobile;
	        while(firstDigit >= 10){
	            firstDigit /= 10;
	        }

	        long temp = mobile;
	        int digits = 0;

	        while(temp > 0){
	            digits++;
	            temp /= 10;
	        }

	        if(digits != 10 || !(firstDigit==6 || firstDigit==7 || firstDigit==8 || firstDigit==9)){
	            System.out.println("Mobile must be 10 digits and start with 6,7,8 or 9");
	            continue;
	        }

	        if(mobileExists(mobile)){
	            System.out.println("Mobile already registered");
	            continue;
	        }

	        users[userIndex].mobile = mobile;
	        System.out.println("Mobile number updated successfully\n Redirecting to Profile Page...");
	        myProfile(userIndex);
	        break;
	    }
	}
	
	static boolean payment(Scanner sc,double bookPrice,int userIndex)
	{
	    while(true)
	    {
		    	System.out.println(Cyan + "\n--- Select UPI Application ---" + Reset);
	
		    	System.out.println(Green + "1. GooglePay" + Reset);
		    	System.out.println(Green + "2. PhonePe" + Reset);
		    	System.out.println(Green + "3. Paytm" + Reset);
	
		    	System.out.println(Yellow + "4. Cancel Payment" + Reset);
	
		    	System.out.print(Blue + "Select option: " + Reset);

	        int app = sc.nextInt();
	        String appName = "";

	        if(app==1){
	            appName = "GooglePay";
	        }
	        else if(app==2){
	            appName = "PhonePe";
	        }
	        else if(app==3){
	            appName = "Paytm";
	        }
	        else if(app==4){
	            System.out.println(Red+"Payment Cancelled"+Reset);
	            return false;
	        }
	        else{
	            System.out.println(Red + "Invalid option"+ Reset);
	            continue;
	        }

	        System.out.print("\nProcessing via " + appName + "...");
	        
	        //System.out.print("Redirecting");

		    for(int i=0;i<3;i++){
		        try{
		            Thread.sleep(1000);
		        }catch(Exception e){}
		        System.out.print(".");
		    }

		    System.out.println();

	        if(app==4)
	        {
	            System.out.println(Red+"Payment Cancelled"+Reset);
	            return false;
	        }

	        while(true)
	        {
	            System.out.println("\n1. Pay");
	            System.out.println("2. Show Balance");
	            System.out.println("3. Cancel");

	            int option = sc.nextInt();

	            if(option==2)
	            {
	                boolean success = verifyPin(sc,userIndex);

	                if(success){
	                    System.out.println("Current Balance : Rs."+users[userIndex].balance);
	                }

	                continue;
	            }

	            if(option==3)
	            {
		            	System.out.print("Redirecting");
	
		        	    for(int i=0;i<3;i++){
		        	        try{
		        	            Thread.sleep(1000);
		        	        }catch(Exception e){}
		        	        System.out.print(".");
		        	    }
	
		        	    System.out.println();
	                return false;
	            }

	            if(option==1)
	            {
	                boolean success = verifyPin(sc,userIndex);

	                if(success)
	                {
	                    if(users[userIndex].balance >= bookPrice)
	                    {
	                    	users[userIndex].balance = users[userIndex].balance - bookPrice;
	                    	System.out.println(Green+"Payment Successful"+Reset);
	                        receipt(bookPrice,userIndex,appName);
	                        return true;
	                    }
	                    else
	                    {
	                        System.out.println("Payment Failed : Insufficient Balance");
	                        return false;
	                    }
	                }
	            }
	        }
	    }
	}
	
	static void header(String title,int userIndex){

	    System.out.println(Cyan+"\n================================================="+Reset);
	    System.out.println("            DIGITAL LIBRARY SYSTEM");
	    System.out.println(Cyan+"================================================="+Reset);
	    if(userIndex>=0)
	        System.out.println(Yellow+"User : "+users[userIndex].username+Reset);
	    System.out.println(Yellow+"Page : "+title+Reset);
	    System.out.println(Cyan+"-------------------------------------------------"+Reset);
	}
	
	static boolean verifyPin(Scanner sc,int userIndex){

	    if(users[userIndex].blockUntil != null &&
	       LocalDate.now().isBefore(users[userIndex].blockUntil)){

	        System.out.println("UPI access blocked until " + users[userIndex].blockUntil);
	        return false;
	    }

	    int attempts = 3;

	    while(attempts > 0){

	        System.out.print("Enter UPI PIN: ");
	        int pin = sc.nextInt();

	        if(pin == upiPin){
	            return true;
	        }

	        attempts--;
	        System.out.println("Wrong PIN. Attempts left: " + attempts);
	    }

	    users[userIndex].blockUntil = LocalDate.now().plusDays(1);

	    System.out.println("Too many wrong attempts.");
	    System.out.println("UPI blocked for 1 day.");

	    return false;
	}
	static void receipt(double bookPrice,int userIndex,String appName)
	{
	    Random r = new Random();
	    int txn = 100000 + r.nextInt(900000);

	    LocalDate borrowDate = LocalDate.now();
	    LocalDate validDate = borrowDate.plusDays(7);

	    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	    System.out.println("\n------ Transaction Receipt ------");
	    System.out.println("Payment App    : "+appName);
	    System.out.println("Transaction ID : TXN"+txn);
	    System.out.println("Book Price     : Rs."+bookPrice);
	    System.out.println("Remaining Bal  : Rs."+users[userIndex].balance);
	    System.out.println("Borrow Date    : "+borrowDate.format(format));
	    System.out.println("Valid Till     : "+validDate.format(format));
	    System.out.println("Status         : SUCCESS");
	    System.out.println("---------------------------------");
	    
	    System.out.print("Redirecting");

	    for(int i=0;i<3;i++){
	        try{
	            Thread.sleep(1000);
	        }catch(Exception e){}
	        System.out.print(".");
	    }

	    System.out.println();
	}
}