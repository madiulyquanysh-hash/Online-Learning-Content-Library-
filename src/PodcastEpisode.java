public class PodcastEpisode extends ContentItem implements Downloadable {
    private String host;

    public PodcastEpisode(String title, int year, int dur, String host) {
        super(title, year, dur);
        this.host = host;
    }

    @Override
    public double getLicenseCost(int curYear) {
        int age = getAge(curYear);
        int f;
        if (age <= 2) f = 3; else f = 1;
        return 0.03 * getDur() + f;
    }

    @Override
    public void download() {
        System.out.println("Downloading podcast. Host: " + host);
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 10;
    }

    @Override
    public String toString() {
        return super.toString() + " [Podcast by " + host + "]";
    }
}