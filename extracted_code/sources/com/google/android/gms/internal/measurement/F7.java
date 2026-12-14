package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class F7 implements InterfaceC2272p7 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f29668a;

    static {
        new AtomicInteger();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2272p7
    public final Object a(i9 i9Var) {
        if (this.f29668a) {
            if (((hd.J) i9Var.f30258b).isEmpty()) {
                return ((H7) i9Var.f30257a).d((Uri) i9Var.f30260d);
            }
            throw new C2371z7("Short circuit would skip transforms.");
        }
        Closeable d7 = AbstractC2339w5.d(i9Var);
        try {
            if (!(d7 instanceof InterfaceC2341w7)) {
                throw new IOException("Not convertible and fallback to pipe is disabled.");
            }
            File b7 = ((InterfaceC2341w7) d7).b();
            if (d7 != null) {
                d7.close();
            }
            return b7;
        } catch (Throwable th2) {
            if (d7 != null) {
                try {
                    d7.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }
}
