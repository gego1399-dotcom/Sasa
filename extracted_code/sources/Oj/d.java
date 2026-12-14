package Oj;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class d extends e implements Serializable {
    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return c.f11471a;
    }

    @Override // Oj.e
    public final int a(int i10) {
        return e.f11473b.a(i10);
    }

    @Override // Oj.e
    public final int b() {
        return e.f11473b.b();
    }

    @Override // Oj.e
    public final int c(int i10) {
        return e.f11473b.c(i10);
    }

    @Override // Oj.e
    public final int d(int i10, int i11) {
        return e.f11473b.d(i10, i11);
    }

    @Override // Oj.e
    public final long e() {
        return e.f11473b.e();
    }

    @Override // Oj.e
    public final long f(long j10, long j11) {
        throw null;
    }
}
