package com.google.android.gms.internal.measurement;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class F implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    public static final Bd.r f29651b = new Bd.r(2);

    /* renamed from: a, reason: collision with root package name */
    public int f29652a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i10 = this.f29652a;
        if (i10 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.f29652a = i10 - 1;
    }
}
