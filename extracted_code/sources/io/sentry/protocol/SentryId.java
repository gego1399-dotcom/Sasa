package io.sentry.protocol;

import androidx.room.I;
import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.UUID;

/* loaded from: classes.dex */
public final class SentryId implements P {
    public static final SentryId EMPTY_ID = new SentryId("00000000-0000-0000-0000-000000000000".replace("-", ""));
    private final UUID uuid;
    private volatile String value;

    /* loaded from: classes4.dex */
    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public SentryId deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            return new SentryId(objectReader.W0());
        }
    }

    public SentryId() {
        this((UUID) null);
    }

    private String getValue() {
        String str;
        String str2 = this.value;
        if (str2 != null) {
            return str2;
        }
        synchronized (this) {
            try {
                str = this.value;
                if (str == null) {
                    UUID uuid = this.uuid;
                    str = uuid != null ? normalize(io.sentry.util.r.b(uuid)) : I.e1();
                    this.value = str;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    private String normalize(String str) {
        Charset charset = io.sentry.util.p.f49623a;
        if (str.equals("0000-0000")) {
            str = "00000000-0000-0000-0000-000000000000";
        }
        return str.replace("-", "");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryId.class != obj.getClass()) {
            return false;
        }
        return getValue().equals(((SentryId) obj).getValue());
    }

    public int hashCode() {
        return getValue().hashCode();
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.u(toString());
    }

    public String toString() {
        return getValue();
    }

    public SentryId(UUID uuid) {
        this.uuid = uuid;
    }

    public SentryId(String str) {
        Charset charset = io.sentry.util.p.f49623a;
        String str2 = str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
        if (str2.length() != 32 && str2.length() != 36) {
            throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ".concat(str));
        }
        this.uuid = null;
        this.value = str2.length() == 36 ? str2.replace("-", "") : str2;
    }
}
