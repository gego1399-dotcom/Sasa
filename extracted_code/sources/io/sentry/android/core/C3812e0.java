package io.sentry.android.core;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;

/* renamed from: io.sentry.android.core.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3812e0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f48350a;

    /* renamed from: b, reason: collision with root package name */
    public final N f48351b;

    /* renamed from: c, reason: collision with root package name */
    public NetworkCapabilities f48352c = null;

    /* renamed from: d, reason: collision with root package name */
    public long f48353d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final SentryDateProvider f48354e;

    public C3812e0(IScopes iScopes, N n, SentryDateProvider sentryDateProvider) {
        io.sentry.util.a.p(iScopes, "Scopes are required");
        this.f48350a = iScopes;
        io.sentry.util.a.p(n, "BuildInfoProvider is required");
        this.f48351b = n;
        io.sentry.util.a.p(sentryDateProvider, "SentryDateProvider is required");
        this.f48354e = sentryDateProvider;
    }

    public static Breadcrumb a(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("system");
        breadcrumb.setCategory("network.event");
        breadcrumb.setData("action", str);
        breadcrumb.setLevel(SentryLevel.INFO);
        return breadcrumb;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.f48350a.addBreadcrumb(a("NETWORK_AVAILABLE"));
        this.f48352c = null;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C3810d0 c3810d0;
        long d7 = this.f48354e.a().d();
        NetworkCapabilities networkCapabilities2 = this.f48352c;
        long j10 = this.f48353d;
        N n = this.f48351b;
        if (networkCapabilities2 == null) {
            c3810d0 = new C3810d0(networkCapabilities, n, d7);
        } else {
            C3810d0 c3810d02 = new C3810d0(networkCapabilities2, n, j10);
            c3810d0 = new C3810d0(networkCapabilities, n, d7);
            int abs = Math.abs(c3810d02.f48343c - c3810d0.f48343c);
            int i10 = c3810d0.f48341a;
            int i11 = c3810d02.f48341a;
            int abs2 = Math.abs(i11 - i10);
            int i12 = c3810d0.f48342b;
            int i13 = c3810d02.f48342b;
            int abs3 = Math.abs(i13 - i12);
            boolean z5 = ((double) Math.abs(c3810d02.f48344d - c3810d0.f48344d)) / 1000000.0d < 5000.0d;
            boolean z6 = z5 || abs <= 5;
            boolean z10 = z5 || ((double) abs2) <= Math.max(1000.0d, ((double) Math.abs(i11)) * 0.1d);
            boolean z11 = z5 || ((double) abs3) <= Math.max(1000.0d, ((double) Math.abs(i13)) * 0.1d);
            if (c3810d02.f48345e == c3810d0.f48345e && c3810d02.f48346f.equals(c3810d0.f48346f) && z6 && z10 && z11) {
                c3810d0 = null;
            }
        }
        if (c3810d0 == null) {
            return;
        }
        this.f48352c = networkCapabilities;
        this.f48353d = d7;
        Breadcrumb a2 = a("NETWORK_CAPABILITIES_CHANGED");
        a2.setData("download_bandwidth", Integer.valueOf(c3810d0.f48341a));
        a2.setData("upload_bandwidth", Integer.valueOf(c3810d0.f48342b));
        a2.setData("vpn_active", Boolean.valueOf(c3810d0.f48345e));
        a2.setData("network_type", c3810d0.f48346f);
        int i14 = c3810d0.f48343c;
        if (i14 != 0) {
            a2.setData("signal_strength", Integer.valueOf(i14));
        }
        Hint hint = new Hint();
        hint.set("android:networkCapabilities", c3810d0);
        this.f48350a.addBreadcrumb(a2, hint);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.f48350a.addBreadcrumb(a("NETWORK_LOST"));
        this.f48352c = null;
    }
}
