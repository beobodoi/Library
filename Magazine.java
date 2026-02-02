
public class Magazine extends LibraryItem implements Borrowable {

    private int issueNumber;

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public Magazine(String id, String title, boolean isAvailable, int issueNumber) {
        super(id, title, isAvailable);
        this.issueNumber = issueNumber;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 0.25;
    }

    @Override
    public void checkOut(Member member) {
        if (isIsAvailable()) {

            setIsAvailable(true);
            System.out.println("tạp chí đã đc lấy bởi:" + member.getName());
        } else {
            System.out.println("Tạp chí không khả dụng");
        }
    }

    @Override
    public void returnItem() {

        setIsAvailable(true);
        System.out.println("tạp chí đã đc trả lại");
    }

    @Override
    public String toString() {
        return "Id:" + getId() + "-Title:" + getTitle() + "IssueNumber:" + issueNumber;
    }
}
