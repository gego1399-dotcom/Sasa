package io.sentry.android.core;

import io.sentry.SentryLevel;

/* renamed from: io.sentry.android.core.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC3821k {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48559a;

    static {
        int[] iArr = new int[SentryLevel.values().length];
        f48559a = iArr;
        try {
            iArr[SentryLevel.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48559a[SentryLevel.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f48559a[SentryLevel.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f48559a[SentryLevel.FATAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f48559a[SentryLevel.DEBUG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
