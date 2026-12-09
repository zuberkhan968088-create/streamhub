package streamhub;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/videos")
public class VideoUploadController {

    private final VideoRepository videoRepository;

    public VideoUploadController(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadVideo(

            @RequestParam("title") String title,
            @RequestParam("channelName") String channelName,
            @RequestParam("description") String description,
            @RequestParam("thumbnail") MultipartFile thumbnail,
            @RequestParam("file") MultipartFile file)

            throws IOException {

        File uploadDir = new File("uploads");

        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        String filePath =
                uploadDir.getAbsolutePath()
                        + File.separator
                        + file.getOriginalFilename();

        file.transferTo(new File(filePath));

        File thumbnailDir = new File("thumbnails");

        if (!thumbnailDir.exists()) {
            thumbnailDir.mkdirs();
        }

        String thumbnailPath =
                thumbnailDir.getAbsolutePath()
                        + File.separator
                        + thumbnail.getOriginalFilename();

        thumbnail.transferTo(
                new File(thumbnailPath)
        );

        Video video = new Video();

        video.setTitle(title);
        video.setChannelName(channelName);
        video.setUploadDate(
        new java.sql.Timestamp(
                System.currentTimeMillis()
        )
);
        video.setDescription(description);
        video.setFilename(file.getOriginalFilename());
        video.setThumbnail(
                thumbnail.getOriginalFilename()
        );

        videoRepository.save(video);

        return ResponseEntity.ok(
                "Video uploaded successfully: "
                        + file.getOriginalFilename()
        );
    }

    @GetMapping("/all")
    public String[] getAllVideos() {

        File folder = new File("uploads");

        return folder.list();
    }

    @GetMapping("/db")
    public List<Video> getVideosFromDatabase() {

        return videoRepository.findAll();
    }

    @GetMapping("/search")
    public List<Video> searchVideos(
            @RequestParam String keyword) {

        return videoRepository
                .findByTitleContainingIgnoreCase(
                        keyword
                );
    }

    @GetMapping("/watch/{fileName}")
    public ResponseEntity<Resource> watchVideo(
            @PathVariable String fileName)
            throws Exception {

        Path path =
                Paths.get("uploads")
                        .resolve(fileName);

        Resource resource =
                new UrlResource(
                        path.toUri()
                );

        return ResponseEntity.ok()
                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM
                )
                .body(resource);
    }

    @GetMapping("/thumbnail/{fileName}")
    public ResponseEntity<Resource> getThumbnail(
            @PathVariable String fileName)
            throws Exception {

        Path path =
                Paths.get("thumbnails")
                        .resolve(fileName);

        Resource resource =
                new UrlResource(
                        path.toUri()
                );

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }

    @PostMapping("/like/{id}")
    public ResponseEntity<String> likeVideo(
            @PathVariable Long id) {

        Video video =
                videoRepository
                        .findById(id)
                        .orElse(null);

        if (video == null) {
            return ResponseEntity.ok(
                    "Video Not Found"
            );
        }

        video.setLikes(
                video.getLikes() + 1
        );

        videoRepository.save(video);

        return ResponseEntity.ok(
                "Liked"
        );
    }

    @PostMapping("/view/{id}")
    public ResponseEntity<String> addView(
            @PathVariable Long id) {

        Video video =
                videoRepository
                        .findById(id)
                        .orElse(null);

        if (video == null) {
            return ResponseEntity.ok(
                    "Video Not Found"
            );
        }

        video.setViews(
                video.getViews() + 1
        );

        videoRepository.save(video);

        return ResponseEntity.ok(
                "View Added"
        );
    }
    @GetMapping("/delete/{id}")
public ResponseEntity<String> deleteVideo(
        @PathVariable Long id) {

    Video video =
            videoRepository
                    .findById(id)
                    .orElse(null);

    if (video == null) {

        return ResponseEntity.ok(
                "Video Not Found"
        );
    }

    videoRepository.deleteById(id);

    return ResponseEntity.ok(
            "Video Deleted"
    );
}
}