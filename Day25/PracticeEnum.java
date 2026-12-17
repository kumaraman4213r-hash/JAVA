enum Status {
    Running,
    Failed,
    Pending,
    Success
}

public class PracticeEnum {
    public static void main(String[] args) {
        for (Status status : Status.values()) {
            System.out.println(status + " : " + status.ordinal());

            switch (status) {
                case Running:
                    System.out.println("All Good");
                    break;
                case Failed:
                    System.out.println("Try Again");
                    break;
                case Pending:
                    System.out.println("Please Wait");
                    break;
                case Success:
                    System.out.println("Done");
                    break;
            }
        }
    }
}
