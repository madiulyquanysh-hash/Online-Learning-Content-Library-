public class VideoLecture extends ContentItem implements Downloadable {
    private String quality;

    public VideoLecture(String title, int year, int dur, String quality) {
        super(title, year, dur);
        this.quality = quality;
    }

    @Override
    public double getLicenseCost(int curYear) {
        int age = getAge(curYear);
        int factor;
        if (age <= 2) factor = 5; else factor = 2;
        return 0.05 * getDur() + factor;
    }

    @Override
    public void download() {
        System.out.println("Starting video download. Quality: " + quality);
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() + " [Video, " + quality + "]";
    }
}
