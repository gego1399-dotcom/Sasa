package io.sentry.protocol;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryLevel;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SentryPackage implements P {
    private String name;
    private Map<String, Object> unknown;
    private String version;

    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public SentryPackage deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            objectReader.D();
            String str = null;
            String str2 = null;
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String l02 = objectReader.l0();
                l02.getClass();
                if (l02.equals("name")) {
                    str = objectReader.W0();
                } else if (l02.equals("version")) {
                    str2 = objectReader.W0();
                } else {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.P(iLogger, hashMap, l02);
                }
            }
            objectReader.F();
            if (str == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.j(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (str2 != null) {
                SentryPackage sentryPackage = new SentryPackage(str, str2);
                sentryPackage.setUnknown(hashMap);
                return sentryPackage;
            }
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String NAME = "name";
        public static final String VERSION = "version";
    }

    public SentryPackage(String str, String str2) {
        io.sentry.util.a.p(str, "name is required.");
        this.name = str;
        io.sentry.util.a.p(str2, "version is required.");
        this.version = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SentryPackage.class == obj.getClass()) {
            SentryPackage sentryPackage = (SentryPackage) obj;
            if (Objects.equals(this.name, sentryPackage.name) && Objects.equals(this.version, sentryPackage.version)) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.version);
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        objectWriter.q("name").u(this.name);
        objectWriter.q("version").u(this.version);
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.q(str).I(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.F();
    }

    public void setName(String str) {
        io.sentry.util.a.p(str, "name is required.");
        this.name = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setVersion(String str) {
        io.sentry.util.a.p(str, "version is required.");
        this.version = str;
    }
}
