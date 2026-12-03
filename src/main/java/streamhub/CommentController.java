package streamhub;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentRepository commentRepository;

    public CommentController(
            CommentRepository commentRepository) {

        this.commentRepository = commentRepository;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addComment(

            @RequestParam Long videoId,

            @RequestParam String text) {

        Comment comment = new Comment();

        comment.setVideoId(videoId);

        comment.setCommentText(text);

        commentRepository.save(comment);

        return ResponseEntity.ok(
                "Comment Added"
        );
    }

    @GetMapping("/{videoId}")
    public List<Comment> getComments(
            @PathVariable Long videoId) {

        return commentRepository
                .findByVideoId(videoId);
    }
}