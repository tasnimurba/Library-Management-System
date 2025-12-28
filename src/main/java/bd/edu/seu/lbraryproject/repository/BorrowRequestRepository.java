package bd.edu.seu.lbraryproject.repository;

import bd.edu.seu.lbraryproject.model.BorrowRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowRequestRepository extends JpaRepository<BorrowRequest, Integer>
{
}
