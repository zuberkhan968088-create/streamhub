package streamhub;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class WatchLaterController {

    private final WatchLaterRepository watchLaterRepository;

    private final VideoRepository videoRepository;

    public WatchLaterController(
            WatchLaterRepository watchLaterRepository,
            VideoRepository videoRepository) {

        this.watchLaterRepository =
                watchLaterRepository;

        this.videoRepository =
                videoRepository;
    }

    @GetMapping("/watchlater/add/{videoId}")
    public String addWatchLater(
            @PathVariable Long videoId) {

        WatchLater watchLater =
                new WatchLater();

        watchLater.setVideoId(videoId);

        watchLaterRepository.save(
                watchLater
        );

        return "Added To Watch Later";
    }

    @GetMapping("/watchlater")
    public List<Video> getWatchLaterVideos() {

        List<WatchLater> savedVideos =
                watchLaterRepository.findAll();

        List<Video> videos =
                new ArrayList<>();

        for (WatchLater item : savedVideos) {

            Video video = videoRepository
                    .findById(
                            item.getVideoId()
                    )
                    .orElse(null);

            if(video != null){
                videos.add(video);
            }
        }

        return videos;
    }
}
