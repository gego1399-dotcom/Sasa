package Ml;

import Vl.C1019j;
import Vl.I;
import Vl.InterfaceC1020k;
import Vl.M;
import Vl.s;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements I {

    /* renamed from: a, reason: collision with root package name */
    public final s f10441a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10442b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10443c;

    public b(g gVar) {
        this.f10443c = gVar;
        this.f10441a = new s(((InterfaceC1020k) gVar.f10461f).B());
    }

    @Override // Vl.I
    public final M B() {
        return this.f10441a;
    }

    @Override // Vl.I
    public final void G1(C1019j source, long j10) {
        InterfaceC1020k interfaceC1020k = (InterfaceC1020k) this.f10443c.f10461f;
        Intrinsics.d(source, "source");
        if (this.f10442b) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return;
        }
        interfaceC1020k.K1(j10);
        interfaceC1020k.m0("\r\n");
        interfaceC1020k.G1(source, j10);
        interfaceC1020k.m0("\r\n");
    }

    @Override // Vl.I, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f10442b) {
            return;
        }
        this.f10442b = true;
        ((InterfaceC1020k) this.f10443c.f10461f).m0("0\r\n\r\n");
        s sVar = this.f10441a;
        M m = sVar.f17182e;
        sVar.f17182e = M.f17128d;
        m.a();
        m.b();
        this.f10443c.f10457b = 3;
    }

    @Override // Vl.I, java.io.Flushable
    public final synchronized void flush() {
        if (this.f10442b) {
            return;
        }
        ((InterfaceC1020k) this.f10443c.f10461f).flush();
    }
}
