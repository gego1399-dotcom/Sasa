package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* loaded from: classes3.dex */
public final class X5 implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Inflater f30076a = new Inflater(true);

    public static X5 a() {
        return new X5();
    }

    public final Z5 b(byte[] bArr) {
        Inflater inflater = this.f30076a;
        inflater.setInput(bArr);
        try {
            return Z5.d(Y.j(4096, new Ti.a(2, this)));
        } finally {
            inflater.reset();
        }
    }

    public final Z5 c(Y y6) {
        Inflater inflater = this.f30076a;
        int e10 = y6.e();
        try {
            return Z5.d(Y.j(4096, new InflaterInputStream(new Ti.a(this, y6), inflater, e10 < 0 ? 4096 : Math.min(e10, 4096))));
        } finally {
            inflater.reset();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f30076a.end();
    }
}
