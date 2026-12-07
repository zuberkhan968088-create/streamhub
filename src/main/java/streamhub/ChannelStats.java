package streamhub;

public class ChannelStats {

    private int totalVideos;
    private int totalViews;
    private int totalLikes;

    public ChannelStats(
            int totalVideos,
            int totalViews,
            int totalLikes) {

        this.totalVideos = totalVideos;
        this.totalViews = totalViews;
        this.totalLikes = totalLikes;
    }

    public int getTotalVideos() {
        return totalVideos;
    }

    public int getTotalViews() {
        return totalViews;
    }

    public int getTotalLikes() {
        return totalLikes;
    }
}