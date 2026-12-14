package io.sentry;

import com.checkout.components.wallet.BuildConfig;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.v0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3890v0 {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f49631a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryId f49632b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f49633c;

    /* renamed from: d, reason: collision with root package name */
    public final File f49634d;

    /* renamed from: e, reason: collision with root package name */
    public final double f49635e;

    /* renamed from: f, reason: collision with root package name */
    public final String f49636f = BuildConfig.PLATFORM_TYPE;

    /* renamed from: g, reason: collision with root package name */
    public String f49637g;

    public C3890v0(SentryId sentryId, SentryId sentryId2, Map map, File file, N0 n02) {
        this.f49631a = sentryId;
        this.f49632b = sentryId2;
        this.f49633c = new ConcurrentHashMap(map);
        this.f49634d = file;
        this.f49635e = n02.d() / 1.0E9d;
    }

    public final ProfileChunk a(SentryOptions sentryOptions) {
        ProfileChunk profileChunk = new ProfileChunk(this.f49631a, this.f49632b, this.f49634d, this.f49633c, Double.valueOf(this.f49635e), this.f49636f, sentryOptions);
        profileChunk.f47880k = this.f49637g;
        return profileChunk;
    }
}
