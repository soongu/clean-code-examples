package cleancode.functions.sideeffect;

public class SideEffectBefore {

    private boolean sessionInitialized = false;

    public boolean checkPassword(String stored, String input) {
        if (stored.equals(input)) {
            sessionInitialized = true;
            return true;
        }
        return false;
    }

    public boolean isSessionInitialized() {
        return sessionInitialized;
    }
}
