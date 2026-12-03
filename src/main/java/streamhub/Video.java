package streamhub;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "videos")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String filename;

    private LocalDateTime uploadDate =
            LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }
    private Long likes = 0L;
    private Long views = 0L;
    private String thumbnail;
private String description;
public String getDescription() {
    return description;
}
public Long getLikes() {
    return likes;
}

public void setLikes(Long likes) {
    this.likes = likes;
}
public void setDescription(String description) {
    this.description = description;
}

public Long getViews() {
    return views;
}

public void setViews(Long views) {
    this.views = views;
}
public String getThumbnail() {
    return thumbnail;
}

public void setThumbnail(String thumbnail) {
    this.thumbnail = thumbnail;
}
}