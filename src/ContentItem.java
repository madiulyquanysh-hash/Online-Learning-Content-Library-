import java.time.Year;

public abstract class ContentItem {
    private int id;
    private static int sid = 1;
    private String title;
    private int year;
    private int dur;

    public ContentItem(String title, int year, int dur) {
        this.id = sid++;
        setTitle(title);
        setYear(year);
        setDur(dur);
    }

    public void setTitle(String title) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Empty title");
        }
        this.title = title;
    }

    public void setYear(int year) {
        int cur = Year.now().getValue();
        if (year < 1990 || year > cur) {
            throw new IllegalArgumentException("Wrong year");
        }
        this.year = year;
    }

    public void setDur(int dur) {
        if (dur <= 0) {
            throw new IllegalArgumentException("Dur must be > 0");
        }
        this.dur = dur;
    }

    public int getAge(int curYear) {
        return curYear - year;
    }
    public abstract double getLicenseCost(int curYear);

    @Override
    public String toString() {
        return "ID: " + id + " | " + title + " (" + year + ") | " + dur + " min";
    }

    public int getDur() { return dur; }
}