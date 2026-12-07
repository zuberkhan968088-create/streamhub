package streamhub;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriberRepository
        extends JpaRepository<Subscriber, Long> {

    long countByChannelName(
            String channelName
    );
}