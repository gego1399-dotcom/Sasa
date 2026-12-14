package kl;

import dl.AbstractC3026C;

/* renamed from: kl.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4061e extends AbstractC4064h {

    /* renamed from: c, reason: collision with root package name */
    public static final C4061e f50776c;

    static {
        int i10 = AbstractC4067k.f50784c;
        int i11 = AbstractC4067k.f50785d;
        long j10 = AbstractC4067k.f50786e;
        String str = AbstractC4067k.f50782a;
        C4061e c4061e = new C4061e();
        c4061e.f50778b = new ExecutorC4059c(i10, i11, j10, str);
        f50776c = c4061e;
    }

    @Override // dl.AbstractC3026C
    public final AbstractC3026C R(int i10) {
        il.h.a(i10);
        return i10 >= AbstractC4067k.f50784c ? this : super.R(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        return "Dispatchers.Default";
    }
}
