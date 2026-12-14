package io.sentry;

import java.io.IOException;
import java.util.Locale;

/* loaded from: classes4.dex */
public enum k1 implements P {
    TRACE(1),
    DEBUG(5),
    INFO(9),
    WARN(13),
    ERROR(17),
    FATAL(21);

    private final int severityNumber;

    k1(int i10) {
        this.severityNumber = i10;
    }

    public int getSeverityNumber() {
        return this.severityNumber;
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.u(name().toLowerCase(Locale.ROOT));
    }
}
