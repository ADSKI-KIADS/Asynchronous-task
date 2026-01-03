import java.util.ArrayList;
import java.util.Scanner;

public class ContentDemo {
    private ArrayList<Contentltem> items;
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        items = new ArrayList<>();
        items.add(new VideoLecture(" 1", 2000, 200, "HD"));
        items.add(new PodcastEpisode("1_", 2000, 160, "Ab"));
        items.add(new VideoLecture("2", 2001, 155, "4K"));
        items.add(new PodcastEpisode("2", 2020, 170, "GG"));
        System.out.println("Input the current year(1) OR just set currentYear(2)");
        int choice = ReadInt();
        int currentYear;
        if (choice == 1) {
            currentYear = ReadInt();

        } else {
            currentYear = java.time.Year.now().getValue();
        }
        for (Contentltem item : items) {
            System.out.println(item.toString() + " | licenseCost=" + item.getLicenseCost(currentYear));
            if (item instanceof DownloadAble) {
                if (item instanceof Downloadable d) {
                    d.download();
                    System.out.println("Max downloads/day: " + d.getMaxDownloadsPerDay());
                }

            }
        }

    }
    private int ReadInt () {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
        }
        int value_int = scanner.nextInt();
        scanner.nextLine();
        return value_int;
    }
}
