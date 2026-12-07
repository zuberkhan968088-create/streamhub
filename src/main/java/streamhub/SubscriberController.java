package streamhub;

import org.springframework.web.bind.annotation.*;

@RestController
public class SubscriberController {

    private final SubscriberRepository subscriberRepository;

    public SubscriberController(
            SubscriberRepository subscriberRepository) {

        this.subscriberRepository =
                subscriberRepository;
    }

    @GetMapping("/subscribe/{channelName}")
    public String subscribe(

            @PathVariable String channelName) {

        Subscriber subscriber =
                new Subscriber();

        subscriber.setChannelName(
                channelName
        );

        subscriberRepository.save(
                subscriber
        );

        return "Subscribed";
    }

    @GetMapping("/subscribers/{channelName}")
    public long getSubscribers(

            @PathVariable String channelName) {

        return subscriberRepository
                .countByChannelName(
                        channelName
                );
    }
}