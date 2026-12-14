package io.sentry.android.core;

import io.sentry.ProfileLifecycle;

/* renamed from: io.sentry.android.core.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC3815g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48367a;

    static {
        int[] iArr = new int[ProfileLifecycle.values().length];
        f48367a = iArr;
        try {
            iArr[ProfileLifecycle.TRACE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48367a[ProfileLifecycle.MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
