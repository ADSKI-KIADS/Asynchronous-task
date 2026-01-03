public class PodcastEpisode extends Contentltem implements DownloadAble{
    private String string_hostName;
    public PodcastEpisode(String title, int year, int durationMinutes, String string_hostName) {
        super(title,year,durationMinutes);
        setString_hostName(string_hostName);
    }

    public String getString_hostName() {
        return string_hostName;
    }

    public void setString_hostName(String string_hostName) {
        this.string_hostName = string_hostName;
    }

    public int ageFactor(int currentYear) {
        return getAge(currentYear) <= 2 ? 5 : 2;
    }
    @Override
    public double getLicenseCost(int currentYear) {
        return 0.03*getDurationMinutes() + ageFactor(currentYear);
    }

    @Override
    public String toString() {
        return super.toString() + ", Host Name='" + string_hostName + "'";
    }
    @Override
    public void download() {
        System.out.println("Downloading podcast hosted by " + string_hostName);
    }

    @Override
    public int getMAxDownloadsPerDay() {
        return 10;
    }
}
