package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class ProfileChunk implements P {

    /* renamed from: b, reason: collision with root package name */
    public SentryId f47871b;

    /* renamed from: c, reason: collision with root package name */
    public SentryId f47872c;

    /* renamed from: d, reason: collision with root package name */
    public SdkVersion f47873d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f47874e;

    /* renamed from: f, reason: collision with root package name */
    public String f47875f;

    /* renamed from: g, reason: collision with root package name */
    public String f47876g;

    /* renamed from: h, reason: collision with root package name */
    public String f47877h;

    /* renamed from: i, reason: collision with root package name */
    public String f47878i;

    /* renamed from: j, reason: collision with root package name */
    public double f47879j;

    /* renamed from: k, reason: collision with root package name */
    public String f47880k;

    /* renamed from: l, reason: collision with root package name */
    public final File f47881l;
    public io.sentry.protocol.profiling.a n;

    /* renamed from: o, reason: collision with root package name */
    public ConcurrentHashMap f47882o;
    public String m = null;

    /* renamed from: a, reason: collision with root package name */
    public DebugMeta f47870a = null;

    public ProfileChunk(SentryId sentryId, SentryId sentryId2, File file, AbstractMap abstractMap, Double d7, String str, SentryOptions sentryOptions) {
        this.f47871b = sentryId;
        this.f47872c = sentryId2;
        this.f47881l = file;
        this.f47874e = abstractMap;
        this.f47873d = sentryOptions.getSdkVersion();
        this.f47876g = sentryOptions.getRelease() != null ? sentryOptions.getRelease() : "";
        this.f47877h = sentryOptions.getEnvironment();
        this.f47875f = str;
        this.f47878i = "2";
        this.f47879j = d7.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileChunk)) {
            return false;
        }
        ProfileChunk profileChunk = (ProfileChunk) obj;
        return Objects.equals(this.f47870a, profileChunk.f47870a) && Objects.equals(this.f47871b, profileChunk.f47871b) && Objects.equals(this.f47872c, profileChunk.f47872c) && Objects.equals(this.f47873d, profileChunk.f47873d) && Objects.equals(this.f47874e, profileChunk.f47874e) && Objects.equals(this.f47875f, profileChunk.f47875f) && Objects.equals(this.f47876g, profileChunk.f47876g) && Objects.equals(this.f47877h, profileChunk.f47877h) && Objects.equals(this.f47878i, profileChunk.f47878i) && Objects.equals(this.m, profileChunk.m) && Objects.equals(this.f47882o, profileChunk.f47882o) && Objects.equals(this.n, profileChunk.n);
    }

    public final int hashCode() {
        return Objects.hash(this.f47870a, this.f47871b, this.f47872c, this.f47873d, this.f47874e, this.f47875f, this.f47876g, this.f47877h, this.f47878i, this.m, this.n, this.f47882o);
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f47870a != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.DEBUG_META).I(iLogger, this.f47870a);
        }
        objectWriter.q("profiler_id").I(iLogger, this.f47871b);
        objectWriter.q("chunk_id").I(iLogger, this.f47872c);
        if (this.f47873d != null) {
            objectWriter.q("client_sdk").I(iLogger, this.f47873d);
        }
        Map map = this.f47874e;
        if (!map.isEmpty()) {
            String w6 = objectWriter.w();
            objectWriter.A("");
            objectWriter.q("measurements").I(iLogger, map);
            objectWriter.A(w6);
        }
        objectWriter.q(SentryBaseEvent.JsonKeys.PLATFORM).I(iLogger, this.f47875f);
        objectWriter.q("release").I(iLogger, this.f47876g);
        if (this.f47877h != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.ENVIRONMENT).I(iLogger, this.f47877h);
        }
        objectWriter.q("version").I(iLogger, this.f47878i);
        if (this.f47880k != null) {
            objectWriter.q("content_type").I(iLogger, this.f47880k);
        }
        if (this.m != null) {
            objectWriter.q("sampled_profile").I(iLogger, this.m);
        }
        objectWriter.q("timestamp").I(iLogger, Vb.c.s(this.f47879j));
        if (this.n != null) {
            objectWriter.q("profile").I(iLogger, this.n);
        }
        ConcurrentHashMap concurrentHashMap = this.f47882o;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f47882o.get(str));
            }
        }
        objectWriter.F();
    }
}
