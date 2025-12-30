import java.util.ArrayList;
import java.util.List;
import java.time.Year;

public class ContentDemo {
    public static void main(String[] args) {
        List<ContentItem> list = new ArrayList<>();

        list.add(new VideoLecture("Society", 2024, 40, "HD"));
        list.add(new VideoLecture("Linear ALgebra", 2022, 90, "4K"));
        list.add(new PodcastEpisode("OOP", 2023, 50, "Traxel Xeniya"));
        list.add(new PodcastEpisode("Assembler", 2019, 55, "Nazerke Rustembek"));
        list.add(new PodcastEpisode("Foreign Language", 2025, 25, "Rakisheva Tolkyn"));

        int curYear = Year.now().getValue();

        for (ContentItem item : list) {
            double cost = item.getLicenseCost(curYear);
            System.out.println(item.toString() + " | Cost: " + cost);

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Daily limit: " + d.getMaxDownloadsPerDay());
            }
            System.out.println("---");
        }
    }
}