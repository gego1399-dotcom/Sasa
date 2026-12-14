package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f29029b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f29030a = false;

    public static boolean canUnparcelSafely(String str) {
        synchronized (f29029b) {
        }
        return true;
    }

    public static Integer getUnparcelClientVersion() {
        synchronized (f29029b) {
        }
        return null;
    }

    public abstract boolean prepareForClientVersion(int i10);

    public void setShouldDowngrade(boolean z5) {
        this.f29030a = z5;
    }

    public boolean shouldDowngrade() {
        return this.f29030a;
    }
}
