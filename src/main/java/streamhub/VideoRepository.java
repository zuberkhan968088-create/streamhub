package streamhub;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository
        extends JpaRepository<Video, Long> {

    List<Video> findByTitleContainingIgnoreCase(
            String title
    );

    List<Video> findByChannelName(
            String channelName
    );
    List<Video> findAllByOrderByViewsDesc();
}