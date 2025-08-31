package ir.shariaty.koleposhti.model;

public class Note {
    private String text;
    private String date; // تاریخ شمسی ذخیره می‌شود

    public Note(String text, String date) {
        this.text = text;
        this.date = date;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getDate() { return date; }
}
