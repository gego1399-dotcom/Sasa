package c5;

import A.P;
import Vl.C1019j;
import Vl.I;
import Vl.q;
import java.io.IOException;

/* renamed from: c5.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1586e extends q {

    /* renamed from: b, reason: collision with root package name */
    public final P f23566b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23567c;

    public C1586e(I i10, P p10) {
        super(i10);
        this.f23566b = p10;
    }

    @Override // Vl.q, Vl.I
    public final void G1(C1019j c1019j, long j10) {
        if (this.f23567c) {
            c1019j.skip(j10);
            return;
        }
        try {
            super.G1(c1019j, j10);
        } catch (IOException e10) {
            this.f23567c = true;
            this.f23566b.invoke(e10);
        }
    }

    @Override // Vl.q, Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.f23567c = true;
            this.f23566b.invoke(e10);
        }
    }

    @Override // Vl.q, Vl.I, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.f23567c = true;
            this.f23566b.invoke(e10);
        }
    }
}
