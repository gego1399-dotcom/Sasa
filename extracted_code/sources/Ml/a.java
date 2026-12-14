package Ml;

import Kl.n;
import Vl.C1019j;
import Vl.InterfaceC1021l;
import Vl.K;
import Vl.M;
import Vl.s;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class a implements K {

    /* renamed from: a, reason: collision with root package name */
    public final s f10438a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10439b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10440c;

    public a(g gVar) {
        this.f10440c = gVar;
        this.f10438a = new s(((InterfaceC1021l) gVar.f10460e).B());
    }

    @Override // Vl.K
    public final M B() {
        return this.f10438a;
    }

    @Override // Vl.K
    public long J1(C1019j sink, long j10) {
        g gVar = this.f10440c;
        Intrinsics.d(sink, "sink");
        try {
            return ((InterfaceC1021l) gVar.f10460e).J1(sink, j10);
        } catch (IOException e10) {
            ((n) gVar.f10459d).k();
            a();
            throw e10;
        }
    }

    public final void a() {
        g gVar = this.f10440c;
        int i10 = gVar.f10457b;
        if (i10 == 6) {
            return;
        }
        if (i10 != 5) {
            throw new IllegalStateException("state: " + gVar.f10457b);
        }
        s sVar = this.f10438a;
        M m = sVar.f17182e;
        sVar.f17182e = M.f17128d;
        m.a();
        m.b();
        gVar.f10457b = 6;
    }
}
