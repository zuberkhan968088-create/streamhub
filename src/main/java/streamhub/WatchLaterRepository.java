package streamhub;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WatchLaterRepository
        extends JpaRepository<WatchLater, Long> {

    List<WatchLater> findAll();
}
