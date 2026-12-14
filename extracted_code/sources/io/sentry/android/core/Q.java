package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48203a;

    static {
        int[] iArr = new int[IConnectionStatusProvider.ConnectionStatus.values().length];
        f48203a = iArr;
        try {
            iArr[IConnectionStatusProvider.ConnectionStatus.DISCONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48203a[IConnectionStatusProvider.ConnectionStatus.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
