package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;

/* renamed from: io.sentry.android.core.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3833x {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48687a;

    static {
        int[] iArr = new int[IConnectionStatusProvider.ConnectionStatus.values().length];
        f48687a = iArr;
        try {
            iArr[IConnectionStatusProvider.ConnectionStatus.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48687a[IConnectionStatusProvider.ConnectionStatus.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f48687a[IConnectionStatusProvider.ConnectionStatus.NO_PERMISSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
