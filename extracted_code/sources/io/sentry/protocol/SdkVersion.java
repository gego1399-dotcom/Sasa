package io.sentry.protocol;

import io.sentry.C3850d1;
import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryLevel;
import io.sentry.protocol.SentryPackage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class SdkVersion implements P {
    private Set<String> deserializedIntegrations;
    private Set<SentryPackage> deserializedPackages;
    private String name;
    private Map<String, Object> unknown;
    private String version;

    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public SdkVersion deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            String l02;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            objectReader.D();
            String str = null;
            String str2 = null;
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                l02 = objectReader.l0();
                l02.getClass();
                switch (l02) {
                    case "name":
                        str = objectReader.W0();
                        break;
                    case "version":
                        str2 = objectReader.W0();
                        break;
                    case "packages":
                        ArrayList f22 = objectReader.f2(iLogger, new SentryPackage.Deserializer());
                        if (f22 == null) {
                            break;
                        } else {
                            arrayList.addAll(f22);
                            break;
                        }
                    case "integrations":
                        List list = (List) objectReader.W1();
                        if (list == null) {
                            break;
                        } else {
                            arrayList2.addAll(list);
                            break;
                        }
                    default:
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap, l02);
                        break;
                }
            }
            objectReader.F();
            if (str == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.j(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (str2 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
                iLogger.j(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
                throw illegalStateException2;
            }
            SdkVersion sdkVersion = new SdkVersion(str, str2);
            sdkVersion.deserializedPackages = new CopyOnWriteArraySet(arrayList);
            sdkVersion.deserializedIntegrations = new CopyOnWriteArraySet(arrayList2);
            sdkVersion.setUnknown(hashMap);
            return sdkVersion;
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String INTEGRATIONS = "integrations";
        public static final String NAME = "name";
        public static final String PACKAGES = "packages";
        public static final String VERSION = "version";
    }

    public SdkVersion(String str, String str2) {
        io.sentry.util.a.p(str, "name is required.");
        this.name = str;
        io.sentry.util.a.p(str2, "version is required.");
        this.version = str2;
    }

    public static SdkVersion updateSdkVersion(SdkVersion sdkVersion, String str, String str2) {
        io.sentry.util.a.p(str, "name is required.");
        io.sentry.util.a.p(str2, "version is required.");
        if (sdkVersion == null) {
            return new SdkVersion(str, str2);
        }
        sdkVersion.setName(str);
        sdkVersion.setVersion(str2);
        return sdkVersion;
    }

    public void addIntegration(String str) {
        C3850d1.d().a(str);
    }

    public void addPackage(String str, String str2) {
        C3850d1.d().b(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SdkVersion.class == obj.getClass()) {
            SdkVersion sdkVersion = (SdkVersion) obj;
            if (this.name.equals(sdkVersion.name) && this.version.equals(sdkVersion.version)) {
                return true;
            }
        }
        return false;
    }

    public Set<String> getIntegrationSet() {
        Set<String> set = this.deserializedIntegrations;
        return set != null ? set : C3850d1.d().f49076a;
    }

    public String getName() {
        return this.name;
    }

    public Set<SentryPackage> getPackageSet() {
        Set<SentryPackage> set = this.deserializedPackages;
        return set != null ? set : C3850d1.d().f49077b;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.version});
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        objectWriter.q("name").u(this.name);
        objectWriter.q("version").u(this.version);
        Set<SentryPackage> packageSet = getPackageSet();
        Set<String> integrationSet = getIntegrationSet();
        if (!packageSet.isEmpty()) {
            objectWriter.q(JsonKeys.PACKAGES).I(iLogger, packageSet);
        }
        if (!integrationSet.isEmpty()) {
            objectWriter.q(JsonKeys.INTEGRATIONS).I(iLogger, integrationSet);
        }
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
