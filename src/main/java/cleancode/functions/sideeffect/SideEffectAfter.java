package cleancode.functions.sideeffect;

public class SideEffectAfter {

    private boolean sessionInitialized = false;

    public boolean isPasswordValid(String stored, String input) {
        return stored.equals(input);
    }

    public void initializeSession() {
        sessionInitialized = true;
    }

    public boolean isSessionInitialized() {
        return sessionInitialized;
    }
}
