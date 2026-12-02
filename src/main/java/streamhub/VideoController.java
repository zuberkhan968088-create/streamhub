package streamhub;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VideoController {

    @GetMapping("/videos")
    public String videos() {
        return "Welcome to StreamHub Video Platform";
    }
}