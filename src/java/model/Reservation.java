package model;

public class Reservation {
    private int id;
    private int bookId;
    private String bookTitle;
    private String studentName;
    private String reservationDate;

    public Reservation() {}

    public Reservation(int id, int bookId, String bookTitle, String studentName, String reservationDate) {
        this.id = id;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.studentName = studentName;
        this.reservationDate = reservationDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getReservationDate() { return reservationDate; }
    public void setReservationDate(String reservationDate) { this.reservationDate = reservationDate; }
}
