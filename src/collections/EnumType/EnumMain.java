package collections.EnumType;

enum HttpStatus {
    OK(200, "Success"),
    BAD_REQUEST(400, "Invalid Request");

    private int code;
    private String message;

    HttpStatus(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int code() {
        return code;
    }

    public String message() {
        return message;
    }
}

public class EnumMain{
    public static void main(String[] args) {

        // Access individual enum constants
        HttpStatus status = HttpStatus.OK;

        System.out.println(status);
        System.out.println(status.code());
        System.out.println(status.message());

        // Access another enum constant
        HttpStatus status2 = HttpStatus.BAD_REQUEST;

        System.out.println(status2);
        System.out.println(status2.code());
        System.out.println(status2.message());

        // Iterate through all enum constants
        for (HttpStatus s : HttpStatus.values()) {
            System.out.println(
                    s + " : " + s.code() + " : " + s.message()
            );
        }
    }
}
