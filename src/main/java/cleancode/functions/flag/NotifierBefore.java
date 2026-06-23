package cleancode.functions.flag;

public class NotifierBefore {

    public String notify(String user, String msg, boolean byEmail) {
        if (byEmail) {
            return "EMAIL:" + user + ":" + msg;
        }
        return "SMS:" + user + ":" + msg;
    }
}
