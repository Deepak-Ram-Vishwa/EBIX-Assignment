package com.library.app;

import java.util.Scanner;

import com.library.model.Book;
import com.library.model.DVD;
import com.library.model.Magazine;
import com.library.service.LibraryService;

public class LibraryApp 
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		LibraryService service = new LibraryService();
		int choice;
		do 
		{
			System.out.println("\n      Library Menu ");
            System.out.println("1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Add DVD");
            System.out.println("4. Display All Items");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice)
            {
                case 1:
                	System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String bTitle = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String bAuthor = sc.nextLine();

                    System.out.print("Enter Genre: ");
                    String genre = sc.nextLine();

                    Book book = new Book(bId, bTitle, bAuthor, genre);
                    service.addItem(book);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Magazine ID: ");
                    int mId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String mTitle = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String mAuthor = sc.nextLine();

                    System.out.print("Enter Issue Number: ");
                    int issue = sc.nextInt();

                    Magazine magazine = new Magazine(mId, mTitle, mAuthor, issue);
                    service.addItem(magazine);
                    System.out.println("Magazine added successfully!");
                    break;

                case 3:
                    System.out.print("Enter DVD ID: ");
                    int dId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String dTitle = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String dAuthor = sc.nextLine();

                    System.out.print("Enter Duration (mins): ");
                    int duration = sc.nextInt();

                    DVD dvd = new DVD(dId, dTitle, dAuthor, duration);
                    service.addItem(dvd);
                    System.out.println("DVD added successfully!");
                    break;

                case 4:
                    System.out.println("\n    Library Items ");
                    service.displayAllItems();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
		}while(choice != 5);
	}
}
