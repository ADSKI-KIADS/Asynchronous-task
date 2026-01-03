public abstract class Contentltem {
    protected int id;
    protected static int idGen = 1;
    protected String title;
    protected int year;
    protected int durationMinutes;

    public Contentltem(String title, int year, int durationMinutes) {
        this.id = idGen++;
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if ((title!=null)&&(!title.isBlank())) {
        this.title = title;
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 1900 && year < java.time.Year.now().getValue()) {


            this.year = year;
        }
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes > 0) {
            this.durationMinutes = durationMinutes;
        }
    }

    public int getId() {
        return id;
    }
    public int getAge(int currentYear) {
        return currentYear-year;

    }
    public abstract double getLicenseCost(int currentYear) ;


    public String toString() {
        return "Contentltem{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", durationMinutes=" + durationMinutes +
                '}';
    }
}
