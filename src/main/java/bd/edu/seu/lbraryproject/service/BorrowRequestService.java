package bd.edu.seu.lbraryproject.service;

import bd.edu.seu.lbraryproject.model.BorrowRequest;
import bd.edu.seu.lbraryproject.repository.BorrowRequestRepository;
import org.springframework.stereotype.Service;

@Service
public class BorrowRequestService
{

  private final BorrowRequestRepository borrowRequestRepository;

    public BorrowRequestService(BorrowRequestRepository borrowRequestRepository) {
        this.borrowRequestRepository = borrowRequestRepository;
    }

    public BorrowRequest create(BorrowRequest borrowRequest)
    {

        //habi jabi business logic

        // save = jodi thake tahole update korbe or insert korbe
        return borrowRequestRepository.save(borrowRequest);
    }

}
