
public class Member {

    private String memberId;
    private String name;
    public static int totalMembers = 0;

    public Member() {
        totalMembers++;
        this.memberId = String.format("M%03d", totalMembers);
        this.name = "guest";
    }

    public Member(String name) {
        this();
        this.name = name;
    }

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        totalMembers++;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Member {" + "memberId=" + memberId + ", name='" + name + '}';

    }

    public void setName(String name) {
        this.name = name;
    }
}
