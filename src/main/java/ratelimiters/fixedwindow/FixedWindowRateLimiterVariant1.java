package ratelimiters.fixedwindow;

import java.time.Clock;
import java.util.HashMap;
import java.util.Map;

public class FixedWindowRateLimiterVariant1 {

    private final long windowSizeMillis;
    private final long maxRequests;
    private final Map<String, UserWindow> userWindowMap;
    private final Clock clock;

    public FixedWindowRateLimiterVariant1(long windowSizeMillis, long maxRequests, Clock clock) {
        this.windowSizeMillis = windowSizeMillis;
        this.maxRequests = maxRequests;
        this.clock = clock;
        this.userWindowMap = new HashMap<>();
    }

    public boolean allowed(String userId){
        long now = clock.millis();
//        long windowStartTime = (now / windowSizeMillis) * windowSizeMillis;//Could cause overflow
        long currentBucket = now - (now % windowSizeMillis);// Avoids overflow

        UserWindow userWindow = userWindowMap.computeIfAbsent(userId,
                k -> new UserWindow(currentBucket, 0));

        if(userWindow.windowStartTime != currentBucket){
            userWindow.reset(currentBucket);
        }

        if(userWindow.noOfRequests >= maxRequests){
            return false;
        }

        userWindow.noOfRequests++;
        return true;
    }

    private static class UserWindow{
        long windowStartTime;
        long noOfRequests;

        public UserWindow(long windowStartTime, long noOfRequests) {
            this.windowStartTime = windowStartTime;
            this.noOfRequests = noOfRequests;
        }

        private void reset(long startTime){
            this.windowStartTime = startTime;
            this.noOfRequests = 0;
        }
    }


}
