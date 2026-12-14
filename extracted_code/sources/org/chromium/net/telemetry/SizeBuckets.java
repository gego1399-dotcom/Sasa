package org.chromium.net.telemetry;

import com.google.firebase.messaging.ServiceStarter;

/* loaded from: classes4.dex */
public final class SizeBuckets {
    private SizeBuckets() {
    }

    public static int calcRequestBodySizeBucket(long j10) {
        checkSizeIsValid(j10, "Request body size is negative");
        double d7 = j10 / 1024.0d;
        if (d7 == 0.0d) {
            return 1;
        }
        if (d7 > 0.0d && d7 < 10.0d) {
            return 2;
        }
        if (isInClosedOpenRange(d7, 10, 50)) {
            return 3;
        }
        if (isInClosedOpenRange(d7, 50, 200)) {
            return 4;
        }
        if (isInClosedOpenRange(d7, 200, ServiceStarter.ERROR_UNKNOWN)) {
            return 5;
        }
        if (isInClosedOpenRange(d7, ServiceStarter.ERROR_UNKNOWN, 1000)) {
            return 6;
        }
        return isInClosedOpenRange(d7, 1000, 5000) ? 7 : 8;
    }

    public static int calcRequestHeadersSizeBucket(long j10) {
        checkSizeIsValid(j10, "Request header size is negative");
        double d7 = j10 / 1024.0d;
        if (isInClosedOpenRange(d7, 0, 1)) {
            return 1;
        }
        if (isInClosedOpenRange(d7, 1, 10)) {
            return 2;
        }
        if (isInClosedOpenRange(d7, 10, 25)) {
            return 3;
        }
        if (isInClosedOpenRange(d7, 25, 50)) {
            return 4;
        }
        return isInClosedOpenRange(d7, 50, 100) ? 5 : 6;
    }

    public static int calcResponseBodySizeBucket(long j10) {
        checkSizeIsValid(j10, "Response body size is negative");
        double d7 = j10 / 1024.0d;
        if (d7 == 0.0d) {
            return 1;
        }
        if (d7 > 0.0d && d7 < 10.0d) {
            return 2;
        }
        if (isInClosedOpenRange(d7, 10, 50)) {
            return 3;
        }
        if (isInClosedOpenRange(d7, 50, 200)) {
            return 4;
        }
        if (isInClosedOpenRange(d7, 200, ServiceStarter.ERROR_UNKNOWN)) {
            return 5;
        }
        if (isInClosedOpenRange(d7, ServiceStarter.ERROR_UNKNOWN, 1000)) {
            return 6;
        }
        return isInClosedOpenRange(d7, 1000, 5000) ? 7 : 8;
    }

    public static int calcResponseHeadersSizeBucket(long j10) {
        checkSizeIsValid(j10, "Response header size is negative");
        double d7 = j10 / 1024.0d;
        if (isInClosedOpenRange(d7, 0, 1)) {
            return 1;
        }
        if (isInClosedOpenRange(d7, 1, 10)) {
            return 2;
        }
        if (isInClosedOpenRange(d7, 10, 25)) {
            return 3;
        }
        if (isInClosedOpenRange(d7, 25, 50)) {
            return 4;
        }
        return isInClosedOpenRange(d7, 50, 100) ? 5 : 6;
    }

    private static void checkSizeIsValid(long j10, String str) {
        if (j10 < 0) {
            throw new IllegalArgumentException(str);
        }
    }

    private static boolean isInClosedOpenRange(double d7, int i10, int i11) {
        return d7 >= ((double) i10) && d7 < ((double) i11);
    }
}
