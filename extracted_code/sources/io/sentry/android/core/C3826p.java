package io.sentry.android.core;

import android.content.Context;
import java.util.function.Supplier;

/* renamed from: io.sentry.android.core.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3826p implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f48582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f48583b;

    public /* synthetic */ C3826p(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f48582a = context;
        this.f48583b = sentryAndroidOptions;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        SentryAndroidOptions sentryAndroidOptions = this.f48583b;
        return new k0(this.f48582a, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getExecutorService());
    }
}
