public class Paper {
    private String title;
    private String authors;
    private String abstractText;
    private String publicationDate;
    private String url;
    private int citationCount;

    // Constructor
    public Paper(String title, String authors, String abstractText, String publicationDate, String url, int citationCount) {
        this.title = title;
        this.authors = authors;
        this.abstractText = abstractText;
        this.publicationDate = publicationDate;
        this.url = url;
        this.citationCount = citationCount;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthors() {
        return authors;
    }

    public void setAuthors(String authors) {
        this.authors = authors;
    }

    public String getAbstractText() {
        return abstractText;
    }

    public void setAbstractText(String abstractText) {
        this.abstractText = abstractText;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getCitationCount() {
        return citationCount;
    }

    public void setCitationCount(int citationCount) {
        this.citationCount = citationCount;
    }
}