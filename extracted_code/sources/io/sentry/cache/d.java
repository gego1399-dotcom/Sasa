package io.sentry.cache;

import io.sentry.IOptionsObserver;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* loaded from: classes.dex */
public final class d implements IOptionsObserver {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f49026a;

    public d(SentryAndroidOptions sentryAndroidOptions) {
        this.f49026a = sentryAndroidOptions;
    }

    @Override // io.sentry.IOptionsObserver
    public final void a(Map map) {
        i(map, "tags.json");
    }

    @Override // io.sentry.IOptionsObserver
    public final void b(String str) {
        if (str == null) {
            h("dist.json");
        } else {
            i(str, "dist.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void c(Double d7) {
        if (d7 == null) {
            h("replay-error-sample-rate.json");
        } else {
            i(d7.toString(), "replay-error-sample-rate.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void d(String str) {
        if (str == null) {
            h("environment.json");
        } else {
            i(str, "environment.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void e(String str) {
        if (str == null) {
            h("proguard-uuid.json");
        } else {
            i(str, "proguard-uuid.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void f(SdkVersion sdkVersion) {
        if (sdkVersion == null) {
            h("sdk-version.json");
        } else {
            i(sdkVersion, "sdk-version.json");
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void g(String str) {
        if (str == null) {
            h("release.json");
        } else {
            i(str, "release.json");
        }
    }

    public final void h(String str) {
        b.a(this.f49026a, ".options-cache", str);
    }

    public final void i(Object obj, String str) {
        b.d(this.f49026a, obj, ".options-cache", str);
    }
}
