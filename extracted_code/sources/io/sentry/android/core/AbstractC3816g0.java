package io.sentry.android.core;

import io.sentry.ProfileLifecycle;

/* renamed from: io.sentry.android.core.g0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC3816g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48368a;

    static {
        int[] iArr = new int[ProfileLifecycle.values().length];
        f48368a = iArr;
        try {
            iArr[ProfileLifecycle.TRACE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48368a[ProfileLifecycle.MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
