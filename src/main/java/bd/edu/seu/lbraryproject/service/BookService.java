package bd.edu.seu.lbraryproject.service;

import bd.edu.seu.lbraryproject.model.Book;
import bd.edu.seu.lbraryproject.model.BorrowRequest;
import bd.edu.seu.lbraryproject.repository.BookRepository;
import bd.edu.seu.lbraryproject.repository.BorrowRequestRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService
{
    private final BookRepository bookRepository;
    private final BorrowRequestRepository borrowRequestRepository;

    public BookService(BookRepository bookRepository, BorrowRequestRepository borrowRequestRepository) {
        this.bookRepository = bookRepository;
        this.borrowRequestRepository = borrowRequestRepository;
    }

//book borrow korse eta librarian k janate hobe
    private final List<BorrowRequest> borrowRequests = new ArrayList<>();


    // Save
    public String save(Book book) {
        Optional<Book> existing = bookRepository.findByIsbn(book.getIsbn());
        if (existing.isPresent()) {
            return "ISBN already exists!";
        }
        bookRepository.save(book);
        return "Book saved successfully.";
    }

    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    public String update(Book book) {
        Optional<Book> existing = bookRepository.findByIsbn(book.getIsbn());
        if (existing.isPresent()) {
            Book found = existing.get();
            found.setTitle(book.getTitle());
            found.setAuthor(book.getAuthor());
            found.setPrice(book.getPrice());
            bookRepository.save(found);
            return "Book updated successfully.";
        }
        return "Book not found.";
    }

    public void delete(String isbn) {
        Optional<Book> book = bookRepository.findByIsbn(isbn);
        book.ifPresent(bookRepository::delete);
    }

    public Book getByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn).orElse(null);
    }

//book borrow korse eta librarian k janante hobe (table hishebe)


//    public void addBorrowRequest(BorrowRequest request) {
//        borrowRequests.add(request);
//    }

    public List<BorrowRequest> getAllBorrowRequests() {
        return borrowRequests;
    }

    public void processBorrowRequest(BorrowRequest request) {
        for (String isbn : request.getIsbns()) {
            Optional<Book> optionalBook = bookRepository.findByIsbn(isbn);
            if (optionalBook.isPresent()) {
                Book book = optionalBook.get();
                if (book.getCopies() > 0) {
                    book.setCopies(book.getCopies() - 1); // reduce by 1
                    bookRepository.save(book);
                }
            }
        }
        borrowRequests.add(request);    //view table e borrow er info show koranor jonn
        borrowRequestRepository.save(request);  //Borrow er info database e save korar jonno

    }

}
