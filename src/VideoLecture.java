public class VideoLecture extends Contentltem implements DownloadAble {
    private String string_quality;
    public VideoLecture(String title, int year, int durationMinutes, String string_quality){
        super(title,year,durationMinutes);
        setString_quality(string_quality);
    }

    public String getString_quality() {
        return string_quality;
    }

    public void setString_quality(String string_quality) {
        this.string_quality = string_quality;
    }

    public int ageFactor(int currentYear) {
        return getAge(currentYear) <= 2 ? 5 : 2;
    }
    @Override
    public double getLicenseCost(int currentYear) {
        return 0.05*getDurationMinutes() + ageFactor(currentYear);
    }

    @Override
    public String toString() {
        return super.toString() + ", quality='" + string_quality + "'";
    }

    @Override
    public void download() {
        System.out.println("Downloading video in " + string_quality);
    }

    @Override
    public int getMAxDownloadsPerDay() {
        return 3;
    }
}
