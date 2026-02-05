package repositary;
import model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepositary extends JpaRepository<Book, Integer> {
    // Custom finder methods (optional)
    List<Book> findByTitleContainingIgnoreCase(String title);
}
