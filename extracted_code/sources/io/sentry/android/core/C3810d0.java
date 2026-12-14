package io.sentry.android.core;

import android.net.NetworkCapabilities;
import android.os.Build;

/* renamed from: io.sentry.android.core.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3810d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f48341a;

    /* renamed from: b, reason: collision with root package name */
    public final int f48342b;

    /* renamed from: c, reason: collision with root package name */
    public final int f48343c;

    /* renamed from: d, reason: collision with root package name */
    public final long f48344d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f48345e;

    /* renamed from: f, reason: collision with root package name */
    public final String f48346f;

    public C3810d0(NetworkCapabilities networkCapabilities, N n, long j10) {
        io.sentry.util.a.p(networkCapabilities, "NetworkCapabilities is required");
        io.sentry.util.a.p(n, "BuildInfoProvider is required");
        this.f48341a = networkCapabilities.getLinkDownstreamBandwidthKbps();
        this.f48342b = networkCapabilities.getLinkUpstreamBandwidthKbps();
        int signalStrength = Build.VERSION.SDK_INT >= 29 ? networkCapabilities.getSignalStrength() : 0;
        this.f48343c = signalStrength > -100 ? signalStrength : 0;
        this.f48345e = networkCapabilities.hasTransport(4);
        String d7 = io.sentry.android.core.internal.util.d.d(networkCapabilities);
        this.f48346f = d7 == null ? "" : d7;
        this.f48344d = j10;
    }
}
