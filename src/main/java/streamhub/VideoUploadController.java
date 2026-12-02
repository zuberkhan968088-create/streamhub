package streamhub;

import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;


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
        @RequestParam("description") String description,
        @RequestParam("file") MultipartFile file)
            throws IOException {

       File uploadDir = new File("uploads");    
       System.out.println(uploadDir.getAbsolutePath());
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

       String filePath =
        uploadDir.getAbsolutePath() + File.separator + file.getOriginalFilename();

        file.transferTo(new File(filePath));
        Video video = new Video();

video.setTitle(title);
video.setDescription(description);
video.setFilename(file.getOriginalFilename());

videoRepository.save(video);

        return ResponseEntity.ok(
                "Video uploaded successfully: "
                        + file.getOriginalFilename()
        );
    }
@GetMapping("/db")
public List<Video> getVideosFromDatabase() {
    return videoRepository.findAll();
}

@GetMapping("/all")
public String[] getAllVideos() {

    File folder = new File("uploads");

    return folder.list();
}
@GetMapping("/watch/{fileName}")
public ResponseEntity<Resource> watchVideo(
        @PathVariable String fileName)
        throws Exception {

    Path path =
            Paths.get("uploads")
                    .resolve(fileName);

    Resource resource =
            new UrlResource(path.toUri());

    return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(resource);
}
}