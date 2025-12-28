package bd.edu.seu.lbraryproject.controller;

import bd.edu.seu.lbraryproject.model.Book;
import bd.edu.seu.lbraryproject.model.BorrowRequest;
import bd.edu.seu.lbraryproject.model.User;
import bd.edu.seu.lbraryproject.service.BookService;
import bd.edu.seu.lbraryproject.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class BookController
{
    private final BookService bookService;


    public BookController(BookService bookService) {
        this.bookService = bookService;

    }


//    @GetMapping("/librarian-dashboard")    //html file er naam
//    public String home(Model model) {
//        model.addAttribute("book", new Book());
//        model.addAttribute("books", bookService.listAll());
//        return "librarian-dashboard";
//    }

    @GetMapping("/librarian-dashboard")   //html file er naam
    public String home(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("books", bookService.listAll());

 //book borrow korse eta librarian k janate hobe

        model.addAttribute("borrowRequests", bookService.getAllBorrowRequests());
        return "librarian-dashboard";
    }

    //save
    @PostMapping("/saveBook")
    public String save(@ModelAttribute Book book, Model model) {
        String message = bookService.save(book);
        model.addAttribute("message", message);
        return "redirect:/librarian-dashboard";
    }

    @PostMapping("/updateBook")
    public String update(@ModelAttribute Book book, Model model) {
        String message = bookService.update(book);
        model.addAttribute("message", message);
        return "redirect:/librarian-dashboard";
    }

    @PostMapping("/deleteBook")
    public String delete(@RequestParam("isbn") String isbn) {
        bookService.delete(isbn);
        return "redirect:/librarian-dashboard";
    }

    @PostMapping("/getBook")
    public String getBook(@RequestParam("isbn") String isbn, Model model) {
        Book book = bookService.getByIsbn(isbn);
        if (book != null) {
            model.addAttribute("book", book);
        } else {
            model.addAttribute("book", new Book());
            model.addAttribute("error", "Book not found!");
        }
        model.addAttribute("books", bookService.listAll());
        return "librarian-dashboard";
    }




//member-dashboard e librarian-dashboard er book list(Book.Java) tar table pass korano+member book borrow korte hole select korbe then borrow korbe
      @GetMapping("/member-dashboard")
        public String showMemberDashboard(Model model) {
               model.addAttribute("books", bookService.listAll());
             return "member-dashboard";
   }


//    @PostMapping("/borrowBooks")
//    public String borrowBooks(@RequestParam("selectedIsbns") List<String> selectedIsbns, Model model) {
//        // You can add logic to update copies here if needed
//        model.addAttribute("message", "You have requested to borrow: " + String.join(", ", selectedIsbns));
//        model.addAttribute("books", bookService.listAll());
//        return "member-dashboard";
//    }

//ki ki select kore borrow korbo
    @PostMapping("/borrowBooks")
    public String borrowBooks(@RequestParam("selectedIsbns") List<String> selectedIsbns,
                              @RequestParam("memberName") String memberName,
                              Model model)
    {


 //book borrow korse eta librarian k janate hobe
        BorrowRequest request = new BorrowRequest(memberName, selectedIsbns);

        bookService.processBorrowRequest(request);  // 🔁 Now using the new method

//table pass
        model.addAttribute("message", "You have requested to borrow: " + String.join(", ", selectedIsbns));
        model.addAttribute("books", bookService.listAll());
        return "member-dashboard";
    }



//

//late fine er jonno(book return)

//    @PostMapping("/returnBook")
//    public String returnBook(@RequestParam("index") int index, Model model) {
//        List<BorrowRequest> requests = bookService.getAllBorrowRequests();
//        if (index >= 0 && index < requests.size()) {
//            requests.get(index).setReturnDate(LocalDate.now());
//        }
//        return "redirect:/librarian-dashboard";
//    }

@PostMapping("/returnBook")
public String returnBook(@RequestParam("index") int index) {
    List<BorrowRequest> requests = bookService.getAllBorrowRequests();
    if (index >= 0 && index < requests.size()) {
        BorrowRequest req = requests.get(index);
        req.setReturnDate(LocalDate.now());
        req.calculateFine(); // <--- This line is important
    }
    return "redirect:/librarian-dashboard";
}
}

