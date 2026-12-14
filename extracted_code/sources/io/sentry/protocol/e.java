package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes.dex */
public enum e implements P {
    PORTRAIT,
    LANDSCAPE;

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.u(toString().toLowerCase(Locale.ROOT));
    }
}
