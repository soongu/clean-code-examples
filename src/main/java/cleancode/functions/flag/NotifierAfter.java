package cleancode.functions.flag;

public class NotifierAfter {

    public String sendEmail(String user, String msg) {
        return "EMAIL:" + user + ":" + msg;
    }

    public String sendSms(String user, String msg) {
        return "SMS:" + user + ":" + msg;
    }
}
