package io.sentry;

import java.io.IOException;
import java.util.Locale;

/* loaded from: classes.dex */
public enum SentryLevel implements P {
    DEBUG,
    INFO,
    WARNING,
    ERROR,
    FATAL;

    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public SentryLevel deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            return SentryLevel.valueOf(objectReader.W0().toUpperCase(Locale.ROOT));
        }
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.u(name().toLowerCase(Locale.ROOT));
    }
}
