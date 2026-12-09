package streamhub;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VideoController {

    private final VideoRepository videoRepository;

    public VideoController(
            VideoRepository videoRepository) {

        this.videoRepository =
                videoRepository;
    }

    @GetMapping("/videos")
    public String videos() {

        return "Welcome to StreamHub Video Platform";
    }

    @GetMapping("/videos/channel/{channelName}")
    public List<Video> getChannelVideos(

            @PathVariable String channelName) {

        return videoRepository
                .findByChannelName(
                        channelName
                );
    }
    @GetMapping("/channel-stats/{channelName}")
public ChannelStats getChannelStats(
        @PathVariable String channelName) {

    List<Video> videos =
            videoRepository
                    .findByChannelName(
                            channelName
                    );

    int totalVideos =
            videos.size();

    int totalViews = 0;

    int totalLikes = 0;

    for (Video video : videos) {

        totalViews += video.getViews();

        totalLikes += video.getLikes();
    }

    return new ChannelStats(
            totalVideos,
            totalViews,
            totalLikes
    );
}
@GetMapping("/videos/trending")
public List<Video> trendingVideos() {

    return videoRepository
            .findAllByOrderByViewsDesc();
}
}