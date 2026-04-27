package ratelimiters.fixedwindow;

import java.time.Clock;
import java.util.HashMap;
import java.util.Map;

public class FixedWindowRateLimiter {

    private final long windowLengthMillis;
    private final long maxRequests;
    private final Clock clock;
    private final Map<String, UserWindow> userWindowMap;

    public FixedWindowRateLimiter(long windowLengthMillis, long maxRequests, Clock clock) {
        this.windowLengthMillis = windowLengthMillis;
        this.maxRequests = maxRequests;
        this.clock = clock;
        userWindowMap = new HashMap<>();
    }

    public boolean allowed(String userId){
        long now = clock.millis();
        UserWindow window = userWindowMap.computeIfAbsent(userId,
                k -> new UserWindow(now, 0));

        if(window.getWindowStartTime() + windowLengthMillis <= now){
            window.setWindowStartTime(now);
            window.setNoOfRequests(0);
        }

        long reqCount = window.getNoOfRequests();

        if(reqCount >= maxRequests){
            return false;
        }

        window.incrementNoOfRequests();
        return true;
    }

    private static class UserWindow {
        private long windowStartTime;
        private long noOfRequests;

        public UserWindow(long windowStartTime, long noOfRequests) {
            this.windowStartTime = windowStartTime;
            this.noOfRequests = noOfRequests;
        }

        public long getWindowStartTime() {
            return windowStartTime;
        }

        public void setWindowStartTime(long windowStartTime) {
            this.windowStartTime = windowStartTime;
        }

        public long getNoOfRequests() {
            return noOfRequests;
        }

        public void setNoOfRequests(long noOfRequests) {
            this.noOfRequests = noOfRequests;
        }

        public void incrementNoOfRequests(){
            this.noOfRequests++;
        }
    }
}
